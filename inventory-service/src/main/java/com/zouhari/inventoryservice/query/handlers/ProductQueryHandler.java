package com.zouhari.inventoryservice.query.handlers;

import com.zouhari.inventoryservice.query.entities.Product;
import com.zouhari.inventoryservice.query.repositories.ProductRepository;
import com.zouhari.inventoryservice.query.queries.*;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import java.util.List;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Component
@RequiredArgsConstructor
public class ProductQueryHandler {
    private final ProductRepository repository;
    @QueryHandler public List<Product> handle(GetAllProductQuery q) { return repository.findAll(); }
    @QueryHandler public List<Product> handle(GetProductByIdQuery q) { return repository.findById(q.id()).stream().toList(); }
}
