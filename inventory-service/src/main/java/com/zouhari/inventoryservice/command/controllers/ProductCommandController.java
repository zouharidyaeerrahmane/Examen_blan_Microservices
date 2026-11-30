package com.zouhari.inventoryservice.command.controllers;

import com.zouhari.inventoryservice.command.commands.*;
import com.zouhari.inventoryservice.command.dto.ProductRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import lombok.RequiredArgsConstructor;
import java.util.*;
import com.zouhari.inventoryservice.query.queries.GetCategoryByIdQuery;
import com.zouhari.inventoryservice.query.entities.Category;
import org.axonframework.queryhandling.QueryGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.springframework.web.server.ResponseStatusException;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@RestController
@RequestMapping("/commands/products")
@RequiredArgsConstructor
public class ProductCommandController {
    private final CommandGateway commandGateway;
    private final QueryGateway queryGateway;
    @PostMapping
    public ResponseEntity<Map<String,String>> create(@RequestBody ProductRequestDTO request) {
        if (request.categoryId() == null || queryGateway.query(new GetCategoryByIdQuery(request.categoryId()), ResponseTypes.multipleInstancesOf(Category.class)).join().isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found");
        String id = UUID.randomUUID().toString();
        commandGateway.sendAndWait(new CreateProductCommand(id, request.name(), request.price(), request.stockQuantity(), request.status(), request.categoryId()));
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id", id));
    }
    @PutMapping("/{id}")
    public Map<String,String> update(@PathVariable String id, @RequestBody ProductRequestDTO request) {
        if (request.categoryId() == null || queryGateway.query(new GetCategoryByIdQuery(request.categoryId()), ResponseTypes.multipleInstancesOf(Category.class)).join().isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found");
        commandGateway.sendAndWait(new UpdateProductCommand(id, request.name(), request.price(), request.stockQuantity(), request.status(), request.categoryId()));
        return Map.of("id", id);
    }
}
