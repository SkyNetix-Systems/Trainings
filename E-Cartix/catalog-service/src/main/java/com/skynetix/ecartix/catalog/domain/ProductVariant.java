package com.skynetix.ecartix.catalog.domain;

import com.skynetix.ecartix.common.domain.BaseEntity;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "product_variants", uniqueConstraints = @UniqueConstraint(columnNames = "sku"))
public class ProductVariant extends BaseEntity {
    @Column(columnDefinition = "jsonb")
    private final String attributesJson = "{}";
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id")
    private Product product;
    @Column(nullable = false, length = 80)
    private String sku;
    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal price;
    @Column(nullable = false, length = 3)
    private String currency = "INR";

    protected ProductVariant() {
    }

    public ProductVariant(Product product, String sku, BigDecimal price, String currency) {
        this.product = product;
        this.sku = sku;
        this.price = price;
        this.currency = currency;
    }

    public Product getProduct() {
        return product;
    }

    public String getSku() {
        return sku;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getCurrency() {
        return currency;
    }
}
