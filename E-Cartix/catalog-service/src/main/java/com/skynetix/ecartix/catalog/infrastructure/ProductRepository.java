package com.skynetix.ecartix.catalog.infrastructure;

import com.skynetix.ecartix.catalog.domain.Product;
import com.skynetix.ecartix.catalog.domain.ProductStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
    Optional<Product> findBySlug(String slug);

    Page<Product> findByStatus(ProductStatus status, Pageable pageable);

    boolean existsBySlug(String slug);
}
