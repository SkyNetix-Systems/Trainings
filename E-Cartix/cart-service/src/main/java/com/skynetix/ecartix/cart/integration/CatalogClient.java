package com.skynetix.ecartix.cart.integration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import java.util.UUID;

@Component
public class CatalogClient {
    private final RestClient client;
    public CatalogClient(RestClient.Builder builder,
                         @Value("${ecartix.services.catalog-url:http://localhost:8082}") String baseUrl) {
        this.client = builder.baseUrl(baseUrl).build();
    }
    public CatalogVariantResponse getVariant(UUID id) {
        return client.get().uri("/internal/variants/{id}", id)
                .retrieve().body(CatalogVariantResponse.class);
    }
}
