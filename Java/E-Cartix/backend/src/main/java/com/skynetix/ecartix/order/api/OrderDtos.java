package com.skynetix.ecartix.order.api;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;
import java.util.UUID;

public final class OrderDtos {
    private OrderDtos() {
    }

    public record CreateOrderRequest(@NotBlank String orderNumber, @NotNull @DecimalMin("0.00") BigDecimal grandTotal,
                                     @Pattern(regexp = "[A-Z]{3}") String currency) {
    }

    public record OrderResponse(UUID id, String orderNumber, String status, BigDecimal grandTotal, String currency) {
    }
}
