package com.gaurav.nextbillion.controller;

import com.gaurav.nextbillion.dto.CustomRouteResponse;
import com.gaurav.nextbillion.dto.OptimizePayloadRequest;
import com.gaurav.nextbillion.dto.nb.NBOptimizationInitialResponse;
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
    public Mono<ResponseEntity<NBOptimizationInitialResponse>> optimize(@RequestBody OptimizePayloadRequest payload) {
        return service.optimizeRoutes(payload.getOrders(), payload.getVehicles(), payload.isSequenceStrictlyByPriority())
            .map(ResponseEntity::ok)
            .doOnError(Throwable::printStackTrace);
    }

    @GetMapping
    public Mono<ResponseEntity<CustomRouteResponse>> getResult(@RequestParam String taskId) {
        return service.getResult(taskId)
            .map(ResponseEntity::ok)
            .doOnError(Throwable::printStackTrace);
    }
}
