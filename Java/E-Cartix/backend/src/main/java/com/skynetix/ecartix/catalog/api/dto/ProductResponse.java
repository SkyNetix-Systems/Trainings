package com.skynetix.ecartix.catalog.api.dto;

import java.util.UUID;

public record ProductResponse(
        UUID id,
        String name,
        String slug,
        String description,
        String brand,
        String status
) {}
