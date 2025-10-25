package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.RoleDto;
import org.example.exception.RoleNotFound;
import org.example.model.ERole;
import org.example.model.RoleModel;
import org.example.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository roleRepository;

    // READ - toate rolurile
    public List<RoleModel> getAllRoles() {
        return roleRepository.findAll();
    }

    // READ - rol după ID
    public Optional<RoleModel> getRoleById(int id) {
        return roleRepository.findById(id);
    }

    // CREATE - creează rol nou
    public RoleModel createRole(RoleModel role) {
        return roleRepository.save(role);
    }

    // UPDATE - modifică rol existent
    public RoleModel updateRole(int id, RoleDto roleDto) {
        RoleModel existing = roleRepository.findById(id)
                .orElseThrow(() -> new RoleNotFound("Rolul nu există cu id: " + id));

        // Map DTO → Entity
        existing.setRole(ERole.valueOf(roleDto.getRole()));

        return roleRepository.save(existing);
    }

    // DELETE - șterge rol
    public void deleteRole(int id) {
        RoleModel existing = roleRepository.findById(id)
                .orElseThrow(() -> new RoleNotFound("Rolul nu există cu id: " + id));
        roleRepository.delete(existing);
    }
}
