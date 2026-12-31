package com.skynetix.ecartix.identity.application;

import com.skynetix.ecartix.identity.api.dto.RegisterRequest;
import com.skynetix.ecartix.identity.api.dto.LoginRequest;
import com.skynetix.ecartix.identity.api.dto.ChangePasswordRequest;
import com.skynetix.ecartix.identity.api.dto.TokenResponse;
import com.skynetix.ecartix.identity.api.dto.UserResponse;
import com.skynetix.ecartix.identity.domain.*;
import com.skynetix.ecartix.identity.infrastructure.RoleRepository;
import com.skynetix.ecartix.identity.infrastructure.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class IdentityService {
    private final UserRepository users;
    private final RoleRepository roles;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokens;
    private final long accessTokenMinutes;

    public IdentityService(UserRepository users, RoleRepository roles, PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager, JwtService jwtService,
            RefreshTokenService refreshTokens,
            @Value("${ecartix.security.jwt.access-token-minutes:15}") long accessTokenMinutes) {
        this.users = users; this.roles = roles; this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager; this.jwtService = jwtService;
        this.refreshTokens = refreshTokens; this.accessTokenMinutes = accessTokenMinutes;
    }

    @Transactional
    public UserResponse register(RegisterRequest request) {
        String email = User.normalizeEmail(request.email());
        if (users.existsByEmail(email)) throw new IllegalArgumentException("An account with this email already exists");
        Role customerRole = roles.findByCode("CUSTOMER")
                .orElseThrow(() -> new IllegalStateException("CUSTOMER role is not seeded"));
        User user = new User(email, passwordEncoder.encode(request.password()),
                request.firstName().trim(), request.lastName().trim(), request.phone(), UserStatus.ACTIVE, false);
        user.addRole(customerRole);
        users.save(user);
        return toResponse(user);
    }

    @Transactional
    public TokenResponse login(LoginRequest request) {
        String email = User.normalizeEmail(request.email());
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, request.password()));
        User user = users.findByEmail(authentication.getName())
                .orElseThrow(() -> new UsernameNotFoundException("Invalid email or password"));
        String access = jwtService.generateAccessToken(user.getEmail(), user.getId());
        String refresh = refreshTokens.issue(user);
        return new TokenResponse("Bearer", access, refresh, accessTokenMinutes * 60, toResponse(user));
    }

    @Transactional
    public TokenResponse refresh(String rawRefreshToken) {
        RefreshToken old = refreshTokens.consume(rawRefreshToken);
        User user = users.findByEmail(old.getUser().getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        if (user.getStatus() != UserStatus.ACTIVE) throw new IllegalArgumentException("Account is not active");
        String access = jwtService.generateAccessToken(user.getEmail(), user.getId());
        String refresh = refreshTokens.issue(user);
        return new TokenResponse("Bearer", access, refresh, accessTokenMinutes * 60, toResponse(user));
    }

    @Transactional
    public void logout(String refreshToken) { refreshTokens.revoke(refreshToken); }

    @Transactional
    public void logoutAll(String email) {
        User user = getUser(email);
        refreshTokens.revokeAll(user.getId());
    }

    @Transactional
    public void changePassword(String email, ChangePasswordRequest request) {
        User user = getUser(email);
        if (!passwordEncoder.matches(request.currentPassword(), user.getPasswordHash()))
            throw new IllegalArgumentException("Current password is incorrect");
        user.changePasswordHash(passwordEncoder.encode(request.newPassword()));
        refreshTokens.revokeAll(user.getId());
    }

    @Transactional(readOnly = true)
    public List<UserResponse> findAll() {
        return users.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public UserResponse findByEmail(String email) { return toResponse(getUser(email)); }

    private User getUser(String email) {
        return users.findByEmail(User.normalizeEmail(email))
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }

    private UserResponse toResponse(User user) {
        Set<String> roleCodes = user.getRoles().stream().map(Role::getCode).collect(Collectors.toSet());
        return new UserResponse(user.getId(), user.getEmail(), user.getFirstName(),
                user.getLastName(), user.getPhone(), user.getStatus().name(), roleCodes);
    }
}
