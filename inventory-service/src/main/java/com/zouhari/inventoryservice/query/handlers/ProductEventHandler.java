package com.zouhari.inventoryservice.query.handlers;

import com.zouhari.inventoryservice.events.*;
import com.zouhari.inventoryservice.query.entities.Product;
import com.zouhari.inventoryservice.query.repositories.ProductRepository;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Component
@ProcessingGroup("product-projection")
@RequiredArgsConstructor
public class ProductEventHandler {
    private final ProductRepository repository;
    @EventHandler
    public void on(ProductCreatedEvent e) { repository.save(new Product(e.id(), e.name(), e.price(), e.stockQuantity(), e.status(), e.categoryId())); }
    @EventHandler
    public void on(ProductUpdatedEvent e) { repository.save(new Product(e.id(), e.name(), e.price(), e.stockQuantity(), e.status(), e.categoryId())); }
}
