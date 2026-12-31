package com.skynetix.ecartix.cart.domain;

import com.skynetix.ecartix.common.domain.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "carts")
public class Cart extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CartStatus status = CartStatus.ACTIVE;

    @Column(name = "guest_token_hash", length = 128)
    private String guestTokenHash;

    @Column(nullable = false)
    private Instant expiresAt;

    protected Cart() {
    }

    public Cart(String guestTokenHash, Instant expiresAt) {
        this.guestTokenHash = guestTokenHash;
        this.expiresAt = expiresAt;
    }

    public CartStatus getStatus() {
        return status;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public void markCheckedOut() {
        if (status != CartStatus.ACTIVE) {
            throw new IllegalStateException("Only an active cart can be checked out");
        }
        status = CartStatus.CHECKED_OUT;
    }
}
