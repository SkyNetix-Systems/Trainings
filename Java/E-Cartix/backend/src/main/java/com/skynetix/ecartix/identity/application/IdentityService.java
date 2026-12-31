package com.skynetix.ecartix.identity.application;

import com.skynetix.ecartix.identity.api.AuthDtos.RegisterRequest;
import com.skynetix.ecartix.identity.api.AuthDtos.UserResponse;
import com.skynetix.ecartix.identity.domain.Role;
import com.skynetix.ecartix.identity.domain.User;
import com.skynetix.ecartix.identity.domain.UserStatus;
import com.skynetix.ecartix.identity.infrastructure.RoleRepository;
import com.skynetix.ecartix.identity.infrastructure.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class IdentityService {
    private final UserRepository users;
    private final RoleRepository roles;
    private final PasswordEncoder passwordEncoder;

    public IdentityService(UserRepository users, RoleRepository roles, PasswordEncoder passwordEncoder) {
        this.users = users;
        this.roles = roles;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponse register(RegisterRequest request) {
        String email = User.normalizeEmail(request.email());
        if (users.existsByEmail(email)) {
            throw new IllegalArgumentException("An account with this email already exists");
        }
        Role customerRole = roles.findByCode("CUSTOMER")
                .orElseThrow(() -> new IllegalStateException("CUSTOMER role is not seeded"));
        User user = new User(email, passwordEncoder.encode(request.password()),
                request.firstName().trim(), request.lastName().trim(), request.phone(),
                UserStatus.ACTIVE, false);
        user.addRole(customerRole);
        users.save(user);
        return toResponse(user);
    }

    @Transactional(readOnly = true)
    public UserResponse findByEmail(String email) {
        User user = users.findByEmail(User.normalizeEmail(email))
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return toResponse(user);
    }

    private UserResponse toResponse(User user) {
        Set<String> roleCodes = user.getRoles().stream().map(Role::getCode).collect(Collectors.toSet());
        return new UserResponse(user.getId(), user.getEmail(), user.getFirstName(),
                user.getLastName(), user.getPhone(), user.getStatus().name(), roleCodes);
    }
}
