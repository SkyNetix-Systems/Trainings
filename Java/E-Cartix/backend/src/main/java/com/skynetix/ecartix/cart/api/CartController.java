package com.skynetix.ecartix.cart.api;

import com.skynetix.ecartix.cart.api.CartDtos.AddCartItemRequest;
import com.skynetix.ecartix.cart.api.CartDtos.CartItemResponse;
import com.skynetix.ecartix.cart.api.CartDtos.CreateCartRequest;
import com.skynetix.ecartix.cart.application.CartService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/cart")
public class CartController {
    private final CartService service;

    public CartController(CartService s) {
        service = s;
    }

    @PostMapping
    public ResponseEntity<Map<String, UUID>> create(@RequestBody(required = false) CreateCartRequest r) {
        UUID id = service.create(r == null ? null : r.guestTokenHash());
        return ResponseEntity.status(201).body(Map.of("cartId", id));
    }

    @PostMapping("/{cartId}/items")
    public ResponseEntity<CartItemResponse> add(@PathVariable UUID cartId, @Valid @RequestBody AddCartItemRequest r) {
        return ResponseEntity.status(201).body(service.add(cartId, r));
    }
}
