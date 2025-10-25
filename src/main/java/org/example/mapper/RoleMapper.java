package org.example.mapper;

import org.example.dto.RoleDto;
import org.example.model.ERole;
import org.example.model.RoleModel;

public class RoleMapper {

    public static RoleDto toDTO(RoleModel role) {
        if (role == null) return null;
        return new RoleDto(role.getId(), role.getRole().name());
    }

    public static RoleModel toEntity(RoleDto dto) {
        if (dto == null) return null;
        RoleModel role = new RoleModel();
        role.setId(dto.getId());

        // Convertim String → ERole
        role.setRole(ERole.valueOf(dto.getRole()));
        return role;
    }
}
