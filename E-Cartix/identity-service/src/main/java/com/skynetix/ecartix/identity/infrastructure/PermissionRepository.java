package com.skynetix.ecartix.identity.infrastructure;

import com.skynetix.ecartix.identity.domain.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PermissionRepository extends JpaRepository<Permission, UUID> {
}
