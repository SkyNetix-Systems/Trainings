package in.anirudhjwala.chaiauth.dtos;

import in.anirudhjwala.chaiauth.entities.enums.Permission;
import in.anirudhjwala.chaiauth.entities.enums.Role;
import lombok.Data;

import java.util.Set;

@Data
public class SignupDto {
    private String email;
    private String password;
    private String name;
    private Set<Role> roles;
    private Set<Permission> permissions;
}
