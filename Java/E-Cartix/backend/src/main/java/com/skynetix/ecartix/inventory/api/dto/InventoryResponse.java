package com.skynetix.ecartix.inventory.api.dto;

import java.util.UUID;

public record InventoryResponse(UUID id, int availableQuantity) {}
