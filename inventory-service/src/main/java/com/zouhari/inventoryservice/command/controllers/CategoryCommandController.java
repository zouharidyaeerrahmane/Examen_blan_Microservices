package com.zouhari.inventoryservice.command.controllers;

import com.zouhari.inventoryservice.command.commands.*;
import com.zouhari.inventoryservice.command.dto.CategoryRequestDTO;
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
@RequestMapping("/commands/categories")
@RequiredArgsConstructor
public class CategoryCommandController {
    private final CommandGateway commandGateway;

    @PostMapping
    public ResponseEntity<Map<String,String>> create(@RequestBody CategoryRequestDTO request) {

        String id = UUID.randomUUID().toString();
        commandGateway.sendAndWait(new CreateCategoryCommand(id, request.name(), request.description()));
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id", id));
    }
    @PutMapping("/{id}")
    public Map<String,String> update(@PathVariable String id, @RequestBody CategoryRequestDTO request) {

        commandGateway.sendAndWait(new UpdateCategoryCommand(id, request.name(), request.description()));
        return Map.of("id", id);
    }
}
