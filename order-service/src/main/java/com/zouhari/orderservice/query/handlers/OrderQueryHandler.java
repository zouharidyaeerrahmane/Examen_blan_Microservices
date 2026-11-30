package com.zouhari.orderservice.query.handlers;

import com.zouhari.orderservice.query.entities.Order;
import com.zouhari.orderservice.query.repositories.OrderRepository;
import com.zouhari.orderservice.query.queries.*;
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
public class OrderQueryHandler {
    private final OrderRepository repository;
    @QueryHandler public List<Order> handle(GetAllOrdersQuery q) { return repository.findAll(); }
    @QueryHandler public List<Order> handle(GetOrderByIdQuery q) { return repository.findById(q.id()).stream().toList(); }
}
