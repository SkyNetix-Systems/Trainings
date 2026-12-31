package com.skynetix.ecartix.order.domain;

import com.skynetix.ecartix.common.domain.BaseEntity;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "orders", uniqueConstraints = @UniqueConstraint(columnNames = "order_number"))
public class Order extends BaseEntity {
    @Column(nullable = false)
    private String orderNumber;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status = OrderStatus.PENDING_PAYMENT;
    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal grandTotal;
    @Column(nullable = false, length = 3)
    private String currency;

    protected Order() {
    }

    public Order(String number, BigDecimal total, String currency) {
        orderNumber = number;
        grandTotal = total;
        this.currency = currency;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void transition(OrderStatus next) {
        boolean allowed = switch (status) {
            case PENDING_PAYMENT ->
                    next == OrderStatus.PAID || next == OrderStatus.PAYMENT_FAILED || next == OrderStatus.CANCELLED;
            case PAID -> next == OrderStatus.CONFIRMED;
            case CONFIRMED -> next == OrderStatus.PROCESSING || next == OrderStatus.CANCELLED;
            case PROCESSING -> next == OrderStatus.PACKED;
            case PACKED -> next == OrderStatus.SHIPPED;
            case SHIPPED -> next == OrderStatus.DELIVERED;
            case DELIVERED -> next == OrderStatus.RETURN_REQUESTED;
            case RETURN_REQUESTED -> next == OrderStatus.RETURNED || next == OrderStatus.DELIVERED;
            case RETURNED -> next == OrderStatus.REFUNDED;
            default -> false;
        };
        if (!allowed) throw new IllegalStateException("Invalid order transition: " + status + " -> " + next);
        status = next;
    }
}
