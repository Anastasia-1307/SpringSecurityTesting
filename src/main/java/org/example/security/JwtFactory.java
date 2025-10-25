package org.example.security;

import lombok.NoArgsConstructor;
import org.example.model.UserModel;
import org.example.model.RoleModel;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

//conversia modelului de utilizator din DB în UserDetails care poate fi folosit de JWT și de Spring Security

@NoArgsConstructor
public class JwtFactory {

    public static JwtUser create(UserModel userModel) {
        return new JwtUser(
                (long)userModel.getId(),
                userModel.getUsername(),
                userModel.getEmail(),
                userModel.getPassword(),
                mapToAuthority(userModel.getRoles())
        );
    }

    private static List<GrantedAuthority> mapToAuthority(Collection<RoleModel> roles) {
        return roles.stream()
                .map(role -> new SimpleGrantedAuthority(role.getRole().name()))
                .collect(Collectors.toList());
    }
}
