package com.skynetix.ecartix.catalog.api;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.UUID;

public final class ProductDtos {
    private ProductDtos() {
    }

    public record CreateProductRequest(@NotBlank @Size(max = 180) String name, @NotBlank @Size(max = 200) String slug,
                                       String description, String brand) {
    }

    public record ProductResponse(UUID id, String name, String slug, String description, String brand, String status) {
    }

    public record CreateVariantRequest(@NotNull UUID productId, @NotBlank String sku,
                                       @NotNull @DecimalMin("0.00") BigDecimal price,
                                       @Pattern(regexp = "[A-Z]{3}") String currency) {
    }

    public record VariantResponse(UUID id, String sku, BigDecimal price, String currency) {
    }
}
