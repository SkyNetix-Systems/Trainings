package com.skynetix.ecartix.identity.api;

import com.skynetix.ecartix.identity.api.dto.RegisterRequest;
import com.skynetix.ecartix.identity.api.dto.LoginRequest;
import com.skynetix.ecartix.identity.api.dto.RefreshRequest;
import com.skynetix.ecartix.identity.api.dto.LogoutRequest;
import com.skynetix.ecartix.identity.api.dto.ChangePasswordRequest;
import com.skynetix.ecartix.identity.api.dto.TokenResponse;
import com.skynetix.ecartix.identity.api.dto.UserResponse;
import com.skynetix.ecartix.identity.api.dto.MessageResponse;
import com.skynetix.ecartix.identity.application.IdentityService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final IdentityService identityService;

    public AuthController(IdentityService identityService) {
        this.identityService = identityService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        return ResponseEntity.status(201)
                .body(identityService.register(request));
    }

    @PostMapping("/login")
    public TokenResponse login(
            @Valid @RequestBody LoginRequest request) {

        return identityService.login(request);
    }

    @PostMapping("/refresh")
    public TokenResponse refresh(
            @Valid @RequestBody RefreshRequest request) {

        return identityService.refresh(request.refreshToken());
    }

    @PostMapping("/logout")
    public MessageResponse logout(
            @Valid @RequestBody LogoutRequest request) {

        identityService.logout(request.refreshToken());

        return new MessageResponse("Logged out");
    }

    @PostMapping("/logout-all")
    public MessageResponse logoutAll(Authentication authentication) {

        identityService.logoutAll(authentication.getName());

        return new MessageResponse(
                "All refresh-token sessions revoked");
    }

    @PutMapping("/change-password")
    public MessageResponse changePassword(
            Authentication authentication,
            @Valid @RequestBody ChangePasswordRequest request) {

        identityService.changePassword(
                authentication.getName(), request);

        return new MessageResponse(
                "Password changed; existing refresh sessions revoked");
    }

    @GetMapping("/me")
    public UserResponse me(Authentication authentication) {

        return identityService.findByEmail(authentication.getName());
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> findAll() {

        return ResponseEntity.ok(identityService.findAll());
    }
}
