package com.skynetix.ecartix.catalog.application;

import com.skynetix.ecartix.catalog.api.ProductDtos.CreateProductRequest;
import com.skynetix.ecartix.catalog.api.ProductDtos.CreateVariantRequest;
import com.skynetix.ecartix.catalog.api.ProductDtos.ProductResponse;
import com.skynetix.ecartix.catalog.api.ProductDtos.VariantResponse;
import com.skynetix.ecartix.catalog.domain.Product;
import com.skynetix.ecartix.catalog.domain.ProductStatus;
import com.skynetix.ecartix.catalog.domain.ProductVariant;
import com.skynetix.ecartix.catalog.infrastructure.ProductRepository;
import com.skynetix.ecartix.catalog.infrastructure.ProductVariantRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class ProductService {
    private final ProductRepository products;
    private final ProductVariantRepository variants;

    public ProductService(ProductRepository products, ProductVariantRepository variants) {
        this.products = products;
        this.variants = variants;
    }

    @Transactional
    public ProductResponse create(CreateProductRequest r) {
        if (products.existsBySlug(r.slug())) throw new IllegalArgumentException("Product slug already exists");
        Product p = products.save(new Product(r.name(), r.slug(), r.description(), r.brand()));
        return map(p);
    }

    @Transactional(readOnly = true)
    public Page<ProductResponse> list(Pageable pageable) {
        return products.findByStatus(ProductStatus.PUBLISHED, pageable).map(this::map);
    }

    @Transactional(readOnly = true)
    public ProductResponse getBySlug(String slug) {
        return map(products.findBySlug(slug).filter(p -> p.getStatus() == ProductStatus.PUBLISHED).orElseThrow(() -> new NoSuchElementException("Product not found")));
    }

    @Transactional
    public void publish(UUID id) {
        Product p = products.findById(id).orElseThrow(() -> new NoSuchElementException("Product not found"));
        p.publish();
    }

    @Transactional
    public VariantResponse addVariant(CreateVariantRequest r) {
        Product p = products.findById(r.productId()).orElseThrow(() -> new NoSuchElementException("Product not found"));
        if (variants.existsBySku(r.sku())) throw new IllegalArgumentException("SKU already exists");
        ProductVariant v = variants.save(new ProductVariant(p, r.sku(), r.price(), r.currency() == null ? "INR" : r.currency()));
        return new VariantResponse(v.getId(), v.getSku(), v.getPrice(), v.getCurrency());
    }

    private ProductResponse map(Product p) {
        return new ProductResponse(p.getId(), p.getName(), p.getSlug(), p.getDescription(), p.getBrand(), p.getStatus().name());
    }
}
