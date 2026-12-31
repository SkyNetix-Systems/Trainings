package com.skynetix.ecartix.catalog.api;

import com.skynetix.ecartix.catalog.infrastructure.ProductVariantRepository;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.NoSuchElementException;
import java.util.UUID;

@RestController
@RequestMapping("/internal/variants")
public class InternalCatalogController {
    private final ProductVariantRepository variants;
    public InternalCatalogController(ProductVariantRepository variants) { this.variants = variants; }

    @GetMapping("/{id}")
    public VariantLookupResponse get(@PathVariable UUID id) {
        var variant = variants.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Variant not found"));
        return new VariantLookupResponse(variant.getId(), variant.getSku(),
                variant.getPrice(), variant.getCurrency());
    }

    public record VariantLookupResponse(UUID id, String sku, BigDecimal price, String currency) {}
}
