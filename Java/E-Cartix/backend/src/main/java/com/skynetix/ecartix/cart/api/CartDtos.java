package com.skynetix.ecartix.cart.api;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public final class CartDtos {
    private CartDtos() {
    }

    public record CreateCartRequest(String guestTokenHash) {
    }

    public record AddCartItemRequest(@NotNull UUID variantId, @Min(1) @Max(99) int quantity) {
    }

    public record CartItemResponse(UUID id, UUID variantId, String sku, int quantity) {
    }
}
