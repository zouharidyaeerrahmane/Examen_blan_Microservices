package com.zouhari.customerservice.command.controllers;

import com.zouhari.customerservice.command.commands.*;
import com.zouhari.customerservice.command.dto.CustomerRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import lombok.RequiredArgsConstructor;
import java.util.*;


/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@RestController
@RequestMapping("/commands/customers")
@RequiredArgsConstructor
public class CustomerCommandController {
    private final CommandGateway commandGateway;

    @PostMapping
    public ResponseEntity<Map<String,String>> create(@RequestBody CustomerRequestDTO request) {

        String id = UUID.randomUUID().toString();
        commandGateway.sendAndWait(new CreateCustomerCommand(id, request.name(), request.address(), request.email(), request.phone()));
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id", id));
    }
    @PutMapping("/{id}")
    public Map<String,String> update(@PathVariable String id, @RequestBody CustomerRequestDTO request) {

        commandGateway.sendAndWait(new UpdateCustomerCommand(id, request.name(), request.address(), request.email(), request.phone()));
        return Map.of("id", id);
    }
}
