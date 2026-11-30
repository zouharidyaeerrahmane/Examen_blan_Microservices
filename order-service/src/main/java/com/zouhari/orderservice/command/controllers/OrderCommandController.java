package com.zouhari.orderservice.command.controllers;

import com.zouhari.orderservice.command.commands.*;
import com.zouhari.orderservice.command.dto.*;
import com.zouhari.orderservice.feign.*;
import com.zouhari.orderservice.model.*;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.*;
import lombok.RequiredArgsConstructor;
import feign.FeignException;
import java.util.*;
import java.math.BigDecimal;
import java.time.Instant;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@RestController
@RequestMapping("/commands/orders")
@RequiredArgsConstructor
public class OrderCommandController {
    private final CommandGateway commandGateway;
    private final CustomerRestClient customers;
    private final ProductRestClient products;
    @PostMapping
    public ResponseEntity<Map<String,String>> create(@RequestBody CreateOrderRequestDTO request) {
        if (request.customerId() == null || request.customerId().isBlank()) throw new IllegalArgumentException("Customer required");
        try { customers.get(request.customerId()); }
        catch (FeignException e) { throw remoteError(e, "Customer"); }
        String id = UUID.randomUUID().toString();
        commandGateway.sendAndWait(new CreateOrderCommand(id, request.customerId(), Instant.now(), request.deliveryDate(), request.deliveryAddress(), resolveLines(request.lines())));
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id", id));
    }
    @PutMapping("/{id}/lines")
    public Map<String,String> lines(@PathVariable String id, @RequestBody UpdateOrderLinesRequestDTO request) {
        commandGateway.sendAndWait(new UpdateOrderLinesCommand(id, resolveLines(request.lines())));
        return Map.of("id", id);
    }
    @PatchMapping("/{id}/status")
    public Map<String,String> status(@PathVariable String id, @RequestBody ChangeOrderStatusRequestDTO request) {
        if (request.status() == null) throw new IllegalArgumentException("Status required");
        commandGateway.sendAndWait(new ChangeOrderStatusCommand(id, request.status(), System.currentTimeMillis()));
        return Map.of("id", id);
    }
    private List<OrderLineData> resolveLines(List<OrderLineRequestDTO> requests) {
        if (requests == null || requests.isEmpty() || requests.size() > 100) throw new IllegalArgumentException("Order requires 1 to 100 lines");
        var result = new ArrayList<OrderLineData>();
        var seen = new HashSet<String>();
        for (var r : requests) {
            if (r == null || r.productId() == null || r.productId().isBlank() || r.quantity() <= 0 || !seen.add(r.productId())) throw new IllegalArgumentException("Invalid or duplicate product");
            ProductRef product;
            try { product = products.get(r.productId()); }
            catch (FeignException e) { throw remoteError(e, "Product"); }
            if (!"AVAILABLE".equals(product.status()) || r.quantity() > product.stockQuantity()) throw new IllegalStateException("Product unavailable or insufficient stock");
            result.add(new OrderLineData(UUID.randomUUID().toString(), product.id(), r.quantity(), product.price(), r.discount() == null ? BigDecimal.ZERO : r.discount()));
        }
        return result;
    }
    private ResponseStatusException remoteError(FeignException e, String resource) {
        return e.status() == 404 ? new ResponseStatusException(HttpStatus.NOT_FOUND, resource + " not found") : new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, resource + " service unavailable");
    }
}
