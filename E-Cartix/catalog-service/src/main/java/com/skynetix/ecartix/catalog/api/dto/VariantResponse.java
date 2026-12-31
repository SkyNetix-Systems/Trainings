package com.skynetix.ecartix.catalog.api.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record VariantResponse(
        UUID id,
        String sku,
        BigDecimal price,
        String currency
) {}
