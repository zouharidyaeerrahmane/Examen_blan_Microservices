package com.zouhari.inventoryservice.query.handlers;

import com.zouhari.inventoryservice.query.entities.Category;
import com.zouhari.inventoryservice.query.repositories.CategoryRepository;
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
public class CategoryQueryHandler {
    private final CategoryRepository repository;
    @QueryHandler public List<Category> handle(GetAllCategoryQuery q) { return repository.findAll(); }
    @QueryHandler public List<Category> handle(GetCategoryByIdQuery q) { return repository.findById(q.id()).stream().toList(); }
}
