package com.skynetix.ecartix.order.application;

import com.skynetix.ecartix.order.api.OrderDtos.CreateOrderRequest;
import com.skynetix.ecartix.order.api.OrderDtos.OrderResponse;
import com.skynetix.ecartix.order.domain.Order;
import com.skynetix.ecartix.order.infrastructure.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {
    private final OrderRepository repository;

    public OrderService(OrderRepository r) {
        repository = r;
    }

    @Transactional
    public OrderResponse create(CreateOrderRequest r) {
        if (repository.findByOrderNumber(r.orderNumber()).isPresent())
            throw new IllegalArgumentException("Order number already exists");
        Order o = repository.save(new Order(r.orderNumber(), r.grandTotal(), r.currency() == null ? "INR" : r.currency()));
        return new OrderResponse(o.getId(), o.getOrderNumber(), o.getStatus().name(), r.grandTotal(), r.currency() == null ? "INR" : r.currency());
    }
}
