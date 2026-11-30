package com.skynetix.backpressure.api;

import com.skynetix.backpressure.model.OrderEvent;
import com.skynetix.backpressure.service.OrderWorkDispatcher;
import org.springframework.http.HttpStatus;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;
    private final OrderWorkDispatcher dispatcher;

    public OrderController(KafkaTemplate<String, OrderEvent> kafkaTemplate,
                           OrderWorkDispatcher dispatcher) {
        this.kafkaTemplate = kafkaTemplate;
        this.dispatcher = dispatcher;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public CompletableFuture<Map<String, Object>> publish(@RequestBody CreateOrderRequest request) {
        String eventId = request.eventId() == null || request.eventId().isBlank()
                ? UUID.randomUUID().toString() : request.eventId();
        OrderEvent event = new OrderEvent(eventId, request.orderId(), request.amount());

        return kafkaTemplate.send("orders", request.orderId(), event).thenApply(result ->
                Map.of("status", "PUBLISHED", "eventId", eventId, "orderId", request.orderId(),
                        "topic", result.getRecordMetadata().topic(),
                        "partition", result.getRecordMetadata().partition(),
                        "offset", result.getRecordMetadata().offset()));
    }

    @GetMapping("/queue")
    public Map<String, Object> queueStatus() {
        return Map.of("queueDepth", dispatcher.queueDepth());
    }

    public record CreateOrderRequest(String eventId, String orderId, BigDecimal amount) {}
}
