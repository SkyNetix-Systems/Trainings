package com.skynetix.ecartix.identity.application;

import com.skynetix.ecartix.identity.domain.RefreshToken;
import com.skynetix.ecartix.identity.domain.User;
import com.skynetix.ecartix.identity.infrastructure.RefreshTokenRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.HexFormat;
import java.util.UUID;

@Service
public class RefreshTokenService {
    private final RefreshTokenRepository tokens;
    private final long lifetimeDays;
    private final SecureRandom random = new SecureRandom();

    public RefreshTokenService(RefreshTokenRepository tokens,
            @Value("${ecartix.security.jwt.refresh-token-days:7}") long lifetimeDays) {
        this.tokens = tokens;
        this.lifetimeDays = lifetimeDays;
    }

    @Transactional
    public String issue(User user) {
        byte[] bytes = new byte[64];
        random.nextBytes(bytes);
        String raw = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
        tokens.save(new RefreshToken(user, hash(raw), Instant.now().plusSeconds(lifetimeDays * 86400)));
        return raw;
    }

    @Transactional
    public RefreshToken consume(String rawToken) {
        RefreshToken token = tokens.findByTokenHash(hash(rawToken))
                .orElseThrow(() -> new IllegalArgumentException("Invalid refresh token"));
        if (!token.isUsable()) throw new IllegalArgumentException("Refresh token expired or revoked");
        token.revoke();
        return token;
    }

    @Transactional
    public void revoke(String rawToken) {
        if (rawToken == null || rawToken.isBlank()) return;
        tokens.findByTokenHash(hash(rawToken)).ifPresent(RefreshToken::revoke);
    }

    @Transactional
    public void revokeAll(UUID userId) {
        tokens.findAllByUser_IdAndRevokedFalse(userId).forEach(RefreshToken::revoke);
    }

    private String hash(String value) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest(value.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (Exception ex) {
            throw new IllegalStateException("Unable to hash refresh token", ex);
        }
    }
}
