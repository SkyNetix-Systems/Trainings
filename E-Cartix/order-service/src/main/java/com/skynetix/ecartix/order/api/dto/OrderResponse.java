package com.skynetix.ecartix.order.api.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record OrderResponse(
        UUID id,
        String orderNumber,
        String status,
        BigDecimal grandTotal,
        String currency
) {}
