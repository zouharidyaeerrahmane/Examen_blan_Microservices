package com.zouhari.orderservice.query.controllers;

import com.zouhari.orderservice.query.entities.Order;
import com.zouhari.orderservice.query.queries.*;
import org.axonframework.queryhandling.QueryGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import lombok.RequiredArgsConstructor;
import java.util.List;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@RestController
@RequestMapping("/query/orders")
@RequiredArgsConstructor
public class OrderQueryController {
    private final QueryGateway queryGateway;
    @GetMapping public List<Order> all() { return queryGateway.query(new GetAllOrdersQuery(), ResponseTypes.multipleInstancesOf(Order.class)).join(); }
    @GetMapping("/{id}") public ResponseEntity<Order> get(@PathVariable String id) {
        return ResponseEntity.of(queryGateway.query(new GetOrderByIdQuery(id), ResponseTypes.multipleInstancesOf(Order.class)).join().stream().findFirst());
    }
}
