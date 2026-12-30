package in.anirudhjwala.chaiauth.utils;

import in.anirudhjwala.chaiauth.entities.enums.Permission;
import in.anirudhjwala.chaiauth.entities.enums.Role;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static in.anirudhjwala.chaiauth.entities.enums.Permission.*;
import static in.anirudhjwala.chaiauth.entities.enums.Role.*;

public class PermissionMapping {
    private static final Map<Role, Set<Permission>> permissionMapping = Map.of(
            USER, Set.of(USER_VIEW, USER_UPDATE, JOB_VIEW),
            HR, Set.of(USER_VIEW, USER_UPDATE, JOB_VIEW, JOB_CREATE, JOB_UPDATE),
            ADMIN, Set.of(USER_VIEW, USER_UPDATE, JOB_VIEW, JOB_CREATE, JOB_UPDATE, USER_DELETE, JOB_DELETE)
    );

    public static Set<SimpleGrantedAuthority> getAuthoritiesForRole(Role role) {
        return permissionMapping.get(role)
                .stream()
                .map(permission -> new SimpleGrantedAuthority(permission.name()))
                .collect(Collectors.toSet());
    }
}
