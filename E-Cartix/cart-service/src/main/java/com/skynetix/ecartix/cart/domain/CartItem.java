package com.skynetix.ecartix.cart.domain;

import com.skynetix.ecartix.common.domain.BaseEntity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "cart_items",
        uniqueConstraints = @UniqueConstraint(columnNames = {"cart_id", "variant_id"}))
public class CartItem extends BaseEntity {
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id", nullable = false)
    private Cart cart;

    @Column(name = "variant_id", nullable = false)
    private UUID variantId;

    @Column(nullable = false, length = 80)
    private String sku;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal unitPrice;

    @Column(nullable = false, length = 3)
    private String currency;

    @Column(nullable = false)
    private int quantity;

    protected CartItem() {}

    public CartItem(Cart cart, UUID variantId, String sku, BigDecimal unitPrice,
                    String currency, int quantity) {
        this.cart = cart;
        this.variantId = variantId;
        this.sku = sku;
        this.unitPrice = unitPrice;
        this.currency = currency;
        setQuantity(quantity);
    }

    public UUID getVariantId() { return variantId; }
    public String getSku() { return sku; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public String getCurrency() { return currency; }
    public int getQuantity() { return quantity; }

    public void setQuantity(int quantity) {
        if (quantity < 1 || quantity > 99) throw new IllegalArgumentException("Quantity must be between 1 and 99");
        this.quantity = quantity;
    }

    public void addQuantity(int additionalQuantity) { setQuantity(this.quantity + additionalQuantity); }
}
