package com.skynetix.ecartix.cart.domain;

import com.skynetix.ecartix.common.domain.BaseEntity;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "carts")
public class Cart extends BaseEntity {
    @Column(name = "guest_token_hash", length = 128)
    private String guestTokenHash;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private final CartStatus status = CartStatus.ACTIVE;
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
}
