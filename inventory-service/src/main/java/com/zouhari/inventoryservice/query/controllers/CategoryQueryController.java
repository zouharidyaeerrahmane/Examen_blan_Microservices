package com.zouhari.inventoryservice.query.controllers;

import com.zouhari.inventoryservice.query.entities.Category;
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
@RequestMapping("/query/categories")
@RequiredArgsConstructor
public class CategoryQueryController {
    private final QueryGateway queryGateway;
    @GetMapping public List<Category> all() { return queryGateway.query(new GetAllCategoryQuery(), ResponseTypes.multipleInstancesOf(Category.class)).join(); }
    @GetMapping("/{id}") public ResponseEntity<Category> get(@PathVariable String id) {
        return ResponseEntity.of(queryGateway.query(new GetCategoryByIdQuery(id), ResponseTypes.multipleInstancesOf(Category.class)).join().stream().findFirst());
    }
}
