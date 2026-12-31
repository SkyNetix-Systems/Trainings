package com.skynetix.ecartix.cart.infrastructure;

import com.skynetix.ecartix.cart.domain.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CartRepository extends JpaRepository<Cart, UUID> {
}
