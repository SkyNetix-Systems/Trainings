package com.skynetix.ecartix.catalog.domain;

import com.skynetix.ecartix.common.domain.BaseEntity;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "products", uniqueConstraints = @UniqueConstraint(columnNames = "slug"))
public class Product extends BaseEntity {
    @ManyToMany
    @JoinTable(name = "product_categories", joinColumns = @JoinColumn(name = "product_id"), inverseJoinColumns = @JoinColumn(name = "category_id"))
    private final Set<Category> categories = new HashSet<>();
    @Column(nullable = false, length = 180)
    private String name;
    @Column(nullable = false, length = 200)
    private String slug;
    @Column(length = 4000)
    private String description;
    private String brand;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductStatus status = ProductStatus.DRAFT;

    protected Product() {
    }

    public Product(String name, String slug, String description, String brand) {
        this.name = name;
        this.slug = slug;
        this.description = description;
        this.brand = brand;
    }

    public String getName() {
        return name;
    }

    public String getSlug() {
        return slug;
    }

    public String getDescription() {
        return description;
    }

    public String getBrand() {
        return brand;
    }

    public ProductStatus getStatus() {
        return status;
    }

    public void update(String name, String slug, String description, String brand) {
        this.name = name;
        this.slug = slug;
        this.description = description;
        this.brand = brand;
    }

    public void publish() {
        status = ProductStatus.PUBLISHED;
    }
}
