package com.skynetix.ecartix.inventory.domain;

import com.skynetix.ecartix.catalog.domain.ProductVariant;
import com.skynetix.ecartix.common.domain.BaseEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "inventory_balances", uniqueConstraints = @UniqueConstraint(columnNames = {"warehouse_id", "variant_id"}))
public class InventoryBalance extends BaseEntity {
    @ManyToOne(optional = false)
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;
    @ManyToOne(optional = false)
    @JoinColumn(name = "variant_id")
    private ProductVariant variant;
    @Column(nullable = false)
    private int onHandQty;
    @Column(nullable = false)
    private int reservedQty;
    @Version
    private long version;

    protected InventoryBalance() {
    }

    public int getAvailableQty() {
        return onHandQty - reservedQty;
    }

    public void adjust(int delta) {
        if (onHandQty + delta < reservedQty)
            throw new IllegalArgumentException("Adjustment would make available stock negative");
        onHandQty += delta;
    }

    public void reserve(int qty) {
        if (qty < 1 || getAvailableQty() < qty) throw new IllegalStateException("Insufficient stock");
        reservedQty += qty;
    }
}
