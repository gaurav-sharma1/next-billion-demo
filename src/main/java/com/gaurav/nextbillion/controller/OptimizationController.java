package com.gaurav.nextbillion.controller;

import com.gaurav.nextbillion.dto.OptimizePayloadRequest;
import com.gaurav.nextbillion.service.OptimizationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/optimize")
public class OptimizationController {

    private final OptimizationService service;

    public OptimizationController(OptimizationService service) {
        this.service = service;
    }

    @PostMapping
    public Mono<ResponseEntity<String>> optimize(@RequestBody OptimizePayloadRequest payload) {
        return service.optimizeRoutes(payload.getOrders(), payload.getVehicles())
            .map(ResponseEntity::ok)
            .onErrorResume(ex -> Mono.just(ResponseEntity.status(500).body("Error: " + ex.getMessage())));
    }

    @GetMapping
    public Mono<ResponseEntity<String>> getResult(@RequestParam String taskId) {
        return service.getResult(taskId)
            .map(ResponseEntity::ok)
            .onErrorResume(ex -> Mono.just(ResponseEntity.status(500).body("Error: " + ex.getCause().toString())));
    }
}
