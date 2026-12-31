package com.skynetix.ecartix.identity.api;

import com.skynetix.ecartix.identity.api.AuthDtos.RegisterRequest;
import com.skynetix.ecartix.identity.api.AuthDtos.UserResponse;
import com.skynetix.ecartix.identity.application.IdentityService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final IdentityService identityService;

    public AuthController(IdentityService identityService) {
        this.identityService = identityService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(201).body(identityService.register(request));
    }

    @GetMapping("/me")
    public UserResponse me(Authentication authentication) {
        return identityService.findByEmail(authentication.getName());
    }
}
