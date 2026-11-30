package com.zouhari.customerservice.query.handlers;

import com.zouhari.customerservice.events.*;
import com.zouhari.customerservice.query.entities.Customer;
import com.zouhari.customerservice.query.repositories.CustomerRepository;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Component
@ProcessingGroup("customer-projection")
@RequiredArgsConstructor
public class CustomerEventHandler {
    private final CustomerRepository repository;
    @EventHandler
    public void on(CustomerCreatedEvent e) { repository.save(new Customer(e.id(), e.name(), e.address(), e.email(), e.phone())); }
    @EventHandler
    public void on(CustomerUpdatedEvent e) { repository.save(new Customer(e.id(), e.name(), e.address(), e.email(), e.phone())); }
}
