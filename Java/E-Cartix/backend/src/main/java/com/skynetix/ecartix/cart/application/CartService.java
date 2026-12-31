package com.skynetix.ecartix.cart.application;

import com.skynetix.ecartix.cart.api.CartDtos.AddCartItemRequest;
import com.skynetix.ecartix.cart.api.CartDtos.CartItemResponse;
import com.skynetix.ecartix.cart.domain.Cart;
import com.skynetix.ecartix.cart.domain.CartItem;
import com.skynetix.ecartix.cart.domain.CartStatus;
import com.skynetix.ecartix.cart.infrastructure.CartItemRepository;
import com.skynetix.ecartix.cart.infrastructure.CartRepository;
import com.skynetix.ecartix.catalog.infrastructure.ProductVariantRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class CartService {
    private final CartRepository carts;
    private final CartItemRepository items;
    private final ProductVariantRepository variants;

    public CartService(CartRepository c, CartItemRepository i, ProductVariantRepository v) {
        carts = c;
        items = i;
        variants = v;
    }

    @Transactional
    public UUID create(String guestTokenHash) {
        return carts.save(new Cart(guestTokenHash, Instant.now().plusSeconds(86400 * 7))).getId();
    }

    @Transactional
    public CartItemResponse add(UUID cartId, AddCartItemRequest r) {
        Cart c = carts.findById(cartId).orElseThrow(() -> new NoSuchElementException("Cart not found"));
        if (c.getStatus() != CartStatus.ACTIVE) throw new IllegalStateException("Cart is not active");
        var v = variants.findById(r.variantId()).orElseThrow(() -> new NoSuchElementException("Variant not found"));
        var item = items.findByCartIdAndVariantId(cartId, v.getId())
                .map(existing -> {
                    existing.addQuantity(r.quantity());
                    return existing;
                })
                .orElseGet(() -> new CartItem(c, v, r.quantity()));
        item = items.save(item);
        return new CartItemResponse(item.getId(), v.getId(), v.getSku(), item.getQuantity());
    }
}
