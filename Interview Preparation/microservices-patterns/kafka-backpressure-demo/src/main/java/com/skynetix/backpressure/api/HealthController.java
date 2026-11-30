package com.skynetix.backpressure.api;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HealthController {
    private final JdbcTemplate jdbc;

    public HealthController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping("/api/health")
    public Map<String, Object> health() {
        Integer orders = jdbc.queryForObject("SELECT COUNT(*) FROM processed_orders", Integer.class);
        Integer events = jdbc.queryForObject("SELECT COUNT(*) FROM processed_events", Integer.class);
        return Map.of("status", "UP", "processedOrders", orders, "processedEvents", events);
    }
}
