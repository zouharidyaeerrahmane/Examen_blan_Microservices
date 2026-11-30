package com.zouhari.inventoryservice.query.controllers;

import com.zouhari.inventoryservice.query.entities.Product;
import com.zouhari.inventoryservice.query.queries.*;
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
@RequestMapping("/query/products")
@RequiredArgsConstructor
public class ProductQueryController {
    private final QueryGateway queryGateway;
    @GetMapping public List<Product> all() { return queryGateway.query(new GetAllProductQuery(), ResponseTypes.multipleInstancesOf(Product.class)).join(); }
    @GetMapping("/{id}") public ResponseEntity<Product> get(@PathVariable String id) {
        return ResponseEntity.of(queryGateway.query(new GetProductByIdQuery(id), ResponseTypes.multipleInstancesOf(Product.class)).join().stream().findFirst());
    }
}
