package com.skynetix.ecartix.cart.integration;
import java.math.BigDecimal;
import java.util.UUID;
public record CatalogVariantResponse(UUID id, String sku, BigDecimal price, String currency) {}
