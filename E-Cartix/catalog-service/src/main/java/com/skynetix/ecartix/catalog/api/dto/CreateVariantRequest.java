package com.skynetix.ecartix.catalog.api.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.util.UUID;

public record CreateVariantRequest(
        @NotNull UUID productId,
        @NotBlank String sku,
        @NotNull @DecimalMin("0.00") BigDecimal price,
        @Pattern(regexp = "[A-Z]{3}") String currency
) {}
