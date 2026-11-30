package com.zouhari.orderservice.query.handlers;

import com.zouhari.orderservice.model.OrderLineData;
import com.zouhari.orderservice.enums.OrderStatus;
import java.time.*;
import java.util.List;
import java.math.BigDecimal;
import com.zouhari.orderservice.events.*;
import com.zouhari.orderservice.query.entities.*;
import com.zouhari.orderservice.query.repositories.OrderRepository;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import java.util.ArrayList;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Component
@ProcessingGroup("order-projection")
@RequiredArgsConstructor
public class OrderEventHandler {
    private final OrderRepository repository;
    @EventHandler public void on(OrderCreatedEvent e) {
        repository.save(new Order(e.id(),e.customerId(),e.orderDate(),e.deliveryDate(),e.deliveryAddress(),OrderStatus.CREATED,e.totalAmount(),map(e.lines())));
    }
    @EventHandler public void on(OrderLinesUpdatedEvent e) {
        Order order = repository.findById(e.id()).orElseThrow();
        order.getLines().clear(); order.getLines().addAll(map(e.lines())); order.setTotalAmount(e.totalAmount()); repository.save(order);
    }
    @EventHandler public void on(OrderActivatedEvent e) { status(e.id(),OrderStatus.ACTIVATED); }
    @EventHandler public void on(OrderStatusChangedEvent e) { status(e.id(),e.status()); }
    private void status(String id, OrderStatus value) { Order order=repository.findById(id).orElseThrow(); order.setStatus(value); repository.save(order); }
    private List<OrderLine> map(List<OrderLineData> data) {
        return new ArrayList<>(data.stream().map(l -> new OrderLine(l.id(),l.productId(),l.quantity(),l.unitPrice(),l.discount())).toList());
    }
}
