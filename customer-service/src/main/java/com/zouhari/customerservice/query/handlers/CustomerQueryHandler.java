package com.zouhari.customerservice.query.handlers;

import com.zouhari.customerservice.query.entities.Customer;
import com.zouhari.customerservice.query.repositories.CustomerRepository;
import com.zouhari.customerservice.query.queries.*;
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
public class CustomerQueryHandler {
    private final CustomerRepository repository;
    @QueryHandler public List<Customer> handle(GetAllCustomerQuery q) { return repository.findAll(); }
    @QueryHandler public List<Customer> handle(GetCustomerByIdQuery q) { return repository.findById(q.id()).stream().toList(); }
}
