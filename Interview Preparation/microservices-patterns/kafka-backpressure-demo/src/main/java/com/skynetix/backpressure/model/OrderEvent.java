package com.skynetix.backpressure.model;

import java.math.BigDecimal;

public record OrderEvent(String eventId, String orderId, BigDecimal amount) {}
