package com.skynetix.ecartix.order.api;

import com.skynetix.ecartix.order.api.OrderDtos.CreateOrderRequest;
import com.skynetix.ecartix.order.api.OrderDtos.OrderResponse;
import com.skynetix.ecartix.order.application.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService s) {
        service = s;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> create(@Valid @RequestBody CreateOrderRequest r) {
        return ResponseEntity.status(201).body(service.create(r));
    }
}
