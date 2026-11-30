package com.skynetix.backpressure.service;

import com.skynetix.backpressure.model.OrderEvent;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {
    private final JdbcTemplate jdbc;

    public OrderService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Transactional
    public void process(OrderEvent event) {
        Integer count = jdbc.queryForObject(
                "SELECT COUNT(*) FROM processed_events WHERE event_id = ?",
                Integer.class, event.eventId());
        if (count != null && count > 0) {
            return; // duplicate Kafka delivery: already applied
        }

        jdbc.update("INSERT INTO processed_events(event_id, order_id) VALUES (?, ?)",
                event.eventId(), event.orderId());

        Integer orderCount = jdbc.queryForObject(
                "SELECT COUNT(*) FROM processed_orders WHERE order_id = ?",
                Integer.class, event.orderId());

        if (orderCount != null && orderCount > 0) {
            jdbc.update("UPDATE processed_orders SET amount = ?, last_event_id = ? WHERE order_id = ?",
                    event.amount(), event.eventId(), event.orderId());
        } else {
            jdbc.update("INSERT INTO processed_orders(order_id, amount, last_event_id) VALUES (?, ?, ?)",
                    event.orderId(), event.amount(), event.eventId());
        }
    }
}
