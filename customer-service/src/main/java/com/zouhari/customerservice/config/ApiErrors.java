package com.zouhari.customerservice.config;

import org.axonframework.commandhandling.CommandExecutionException;
import org.axonframework.commandhandling.NoHandlerForCommandException;
import org.axonframework.modelling.command.AggregateNotFoundException;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.Map;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@RestControllerAdvice
public class ApiErrors {
    @ExceptionHandler({
            IllegalArgumentException.class,
            MethodArgumentNotValidException.class
    })
    public ResponseEntity<?> invalid(Exception e) {
        e.printStackTrace();
        return ResponseEntity.badRequest()
                .body(Map.of("message", "Invalid request: check required fields and values"));
    }

    @ExceptionHandler({IllegalStateException.class, CommandExecutionException.class})
    public ResponseEntity<?> conflict(Exception e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message", "Command rejected: invalid business operation or aggregate state"));
    }

    @ExceptionHandler(AggregateNotFoundException.class)
    public ResponseEntity<?> missing() {
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(NoHandlerForCommandException.class)
    public ResponseEntity<?> unavailable() {
        return ResponseEntity.status(503).body(Map.of("message", "Command service unavailable"));
    }
}
