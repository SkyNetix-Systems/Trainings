package com.skynetix.ecartix.inventory.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public final class InventoryDtos {
    private InventoryDtos() {
    }

    public record AdjustStockRequest(@NotNull UUID balanceId, int quantityDelta, @NotBlank String reason) {
    }

    public record InventoryResponse(UUID id, int availableQuantity) {
    }
}
