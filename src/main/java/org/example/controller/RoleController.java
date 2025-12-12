package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.RoleDto;
import org.example.exception.RoleNotFound;
import org.example.mapper.RoleMapper;
import org.example.model.RoleModel;
import org.example.service.RoleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;

    @GetMapping
    public List<RoleDto> getAllRoles() {
        return roleService.getAllRoles().stream()
                .map(RoleMapper::toDTO)
                .collect(Collectors.toList());
    }
    @GetMapping("/{id}")
    public RoleDto getRoleById(@PathVariable int id) {
        RoleModel role = roleService.getRoleById(id)
                .orElseThrow(() -> new RoleNotFound("Rolul nu există cu id: " + id));
        return RoleMapper.toDTO(role);
    }
    @PostMapping
    public RoleDto createRole(@RequestBody RoleDto roleDto) {
        RoleModel role = RoleMapper.toEntity(roleDto);
        RoleModel saved = roleService.createRole(role);
        return RoleMapper.toDTO(saved);
    }
    @PutMapping("/{id}")
    public RoleDto updateRole(@PathVariable int id, @RequestBody RoleDto roleDto) {
        RoleModel updated = roleService.updateRole(id, roleDto);
        return RoleMapper.toDTO(updated);
    }
    @DeleteMapping("/{id}")
    public void deleteRole(@PathVariable int id) {
        roleService.deleteRole(id);
    }
}
