package com.skynetix.ecartix.order.api.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;

public record CreateOrderRequest(
        @NotBlank String orderNumber,
        @NotNull @DecimalMin("0.00") BigDecimal grandTotal,
        @Pattern(regexp = "[A-Z]{3}") String currency
) {}
