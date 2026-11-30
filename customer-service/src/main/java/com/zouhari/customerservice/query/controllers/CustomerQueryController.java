package com.zouhari.customerservice.query.controllers;

import com.zouhari.customerservice.query.entities.Customer;
import com.zouhari.customerservice.query.queries.*;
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
@RequestMapping("/query/customers")
@RequiredArgsConstructor
public class CustomerQueryController {
    private final QueryGateway queryGateway;
    @GetMapping public List<Customer> all() { return queryGateway.query(new GetAllCustomerQuery(), ResponseTypes.multipleInstancesOf(Customer.class)).join(); }
    @GetMapping("/{id}") public ResponseEntity<Customer> get(@PathVariable String id) {
        return ResponseEntity.of(queryGateway.query(new GetCustomerByIdQuery(id), ResponseTypes.multipleInstancesOf(Customer.class)).join().stream().findFirst());
    }
}
