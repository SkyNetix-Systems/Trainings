package com.skynetix.ecartix.inventory.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record AdjustStockRequest(
        @NotNull UUID balanceId,
        int quantityDelta,
        @NotBlank String reason
) {}
