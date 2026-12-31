package com.skynetix.ecartix.cart.api.dto;

import java.util.UUID;

public record CartItemResponse(
        UUID id,
        UUID variantId,
        String sku,
        int quantity
) {}
