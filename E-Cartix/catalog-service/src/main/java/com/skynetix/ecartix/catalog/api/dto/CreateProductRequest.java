package com.skynetix.ecartix.catalog.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateProductRequest(
        @NotBlank @Size(max = 180) String name,
        @NotBlank @Size(max = 200) String slug,
        String description,
        String brand
) {}
