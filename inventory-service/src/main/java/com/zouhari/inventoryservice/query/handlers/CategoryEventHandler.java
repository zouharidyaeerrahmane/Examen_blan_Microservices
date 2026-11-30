package com.zouhari.inventoryservice.query.handlers;

import com.zouhari.inventoryservice.events.*;
import com.zouhari.inventoryservice.query.entities.Category;
import com.zouhari.inventoryservice.query.repositories.CategoryRepository;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Component
@ProcessingGroup("category-projection")
@RequiredArgsConstructor
public class CategoryEventHandler {
    private final CategoryRepository repository;
    @EventHandler
    public void on(CategoryCreatedEvent e) { repository.save(new Category(e.id(), e.name(), e.description())); }
    @EventHandler
    public void on(CategoryUpdatedEvent e) { repository.save(new Category(e.id(), e.name(), e.description())); }
}
