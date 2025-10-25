package org.example.mapper;

import org.example.dto.UserDto;
import org.example.model.RoleModel;
import org.example.model.UserModel;

import java.util.Set;
import java.util.stream.Collectors;

public class UserMapper {

    public static UserDto toDTO(UserModel user) {
        if (user == null) return null;
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setRoles(
                user.getRoles().stream()
                        .map(role -> role.getRole().name())
                        .collect(Collectors.toSet())
        );
        return dto;
    }
    public static UserModel toEntity(UserDto dto, Set<RoleModel> availableRoles) {
        if (dto == null) return null;

        UserModel user = new UserModel();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        Set<RoleModel> roles = dto.getRoles().stream()
                .map(roleName -> availableRoles.stream()
                        .filter(r -> r.getRole().name().equals(roleName))
                        .findFirst()
                        .orElseThrow(() -> new RuntimeException("Rol inexistent: " + roleName))
                )
                .collect(Collectors.toSet());

        user.setRoles(roles);
        return user;
    }
}
