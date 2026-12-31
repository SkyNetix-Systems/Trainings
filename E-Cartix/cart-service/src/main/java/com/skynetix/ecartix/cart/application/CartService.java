package com.skynetix.ecartix.cart.application;

import com.skynetix.ecartix.cart.api.dto.AddCartItemRequest;
import com.skynetix.ecartix.cart.api.dto.CartItemResponse;
import com.skynetix.ecartix.cart.domain.Cart;
import com.skynetix.ecartix.cart.domain.CartItem;
import com.skynetix.ecartix.cart.domain.CartStatus;
import com.skynetix.ecartix.cart.infrastructure.CartItemRepository;
import com.skynetix.ecartix.cart.infrastructure.CartRepository;
import com.skynetix.ecartix.cart.integration.CatalogClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class CartService {
    private final CartRepository carts;
    private final CartItemRepository items;
    private final CatalogClient catalogClient;

    public CartService(CartRepository carts, CartItemRepository items, CatalogClient catalogClient) {
        this.carts = carts; this.items = items; this.catalogClient = catalogClient;
    }

    @Transactional
    public UUID create(String guestTokenHash) {
        return carts.save(new Cart(guestTokenHash, Instant.now().plusSeconds(604800))).getId();
    }

    @Transactional
    public CartItemResponse add(UUID cartId, AddCartItemRequest request) {
        Cart cart = carts.findById(cartId).orElseThrow(() -> new NoSuchElementException("Cart not found"));
        if (cart.getStatus() != CartStatus.ACTIVE) throw new IllegalStateException("Cart is not active");
        var variant = catalogClient.getVariant(request.variantId());
        CartItem item = items.findByCartIdAndVariantId(cartId, variant.id())
                .map(existing -> { existing.addQuantity(request.quantity()); return existing; })
                .orElseGet(() -> new CartItem(cart, variant.id(), variant.sku(), variant.price(),
                        variant.currency(), request.quantity()));
        item = items.save(item);
        return new CartItemResponse(item.getId(), variant.id(), variant.sku(), item.getQuantity());
    }
}
