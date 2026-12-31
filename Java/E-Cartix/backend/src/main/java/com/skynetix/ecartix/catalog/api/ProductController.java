package com.skynetix.ecartix.catalog.api;

import com.skynetix.ecartix.catalog.api.ProductDtos.CreateProductRequest;
import com.skynetix.ecartix.catalog.api.ProductDtos.CreateVariantRequest;
import com.skynetix.ecartix.catalog.api.ProductDtos.ProductResponse;
import com.skynetix.ecartix.catalog.api.ProductDtos.VariantResponse;
import com.skynetix.ecartix.catalog.application.ProductService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping("/products")
    public Page<ProductResponse> list(@PageableDefault(size = 20, sort = "name") Pageable pageable) {
        return service.list(pageable);
    }

    @GetMapping("/products/{slug}")
    public ProductResponse get(@PathVariable String slug) {
        return service.getBySlug(slug);
    }

    @PostMapping("/admin/products")
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody CreateProductRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(r));
    }

    @PostMapping("/admin/products/{id}/publish")
    public ResponseEntity<Void> publish(@PathVariable UUID id) {
        service.publish(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/admin/product-variants")
    public ResponseEntity<VariantResponse> addVariant(@Valid @RequestBody CreateVariantRequest r) {
        return ResponseEntity.status(201).body(service.addVariant(r));
    }
}
