package com.example.School.management.system.service;

import com.example.School.management.system.dto.RoleRequestDTO;
import com.example.School.management.system.dto.RoleResponseDTO;

import java.util.List;

public interface RoleService {

    RoleResponseDTO createRole(RoleRequestDTO request);

    List<RoleResponseDTO> getAllRoles();

    List<RoleResponseDTO> getActiveRoles();

    RoleResponseDTO getRoleById(Long roleId);

    RoleResponseDTO updateRole(
            Long roleId,
            RoleRequestDTO request
    );

    void deactivateRole(Long roleId);

    void activateRole(Long roleId);
}