package com.example.School.management.system.service;

import com.example.School.management.system.dto.RoleRequestDTO;
import com.example.School.management.system.dto.RoleResponseDTO;
import com.example.School.management.system.model.Role;
import com.example.School.management.system.repository.RoleRepository;
import com.example.School.management.system.service.RoleService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;


    // =====================================================
    // CREATE ROLE
    // =====================================================

    @Override
    public RoleResponseDTO createRole(RoleRequestDTO request) {

        String roleName = request.getRoleName().trim();

        // Check duplicate role
        if (roleRepository.existsByRoleNameIgnoreCase(roleName)) {

            throw new RuntimeException(
                    "Role already exists: " + roleName
            );
        }

        Role role = Role.builder()
                .roleName(roleName)
                .description(
                        request.getDescription() != null
                                ? request.getDescription().trim()
                                : null
                )
                .isActive(
                        request.getIsActive() != null
                                ? request.getIsActive()
                                : true
                )
                .build();

        Role savedRole = roleRepository.save(role);

        return convertToResponse(savedRole);
    }


    // =====================================================
    // GET ALL ROLES
    // =====================================================

    @Override
    @Transactional(readOnly = true)
    public List<RoleResponseDTO> getAllRoles() {

        return roleRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }


    // =====================================================
    // GET ACTIVE ROLES
    // =====================================================

    @Override
    @Transactional(readOnly = true)
    public List<RoleResponseDTO> getActiveRoles() {

        return roleRepository
                .findByIsActiveTrue()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }


    // =====================================================
    // GET ROLE BY ID
    // =====================================================

    @Override
    @Transactional(readOnly = true)
    public RoleResponseDTO getRoleById(Long roleId) {

        Role role = roleRepository.findById(roleId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Role not found with ID: " + roleId
                        )
                );

        return convertToResponse(role);
    }


    // =====================================================
    // UPDATE ROLE
    // =====================================================

    @Override
    public RoleResponseDTO updateRole(
            Long roleId,
            RoleRequestDTO request) {

        Role role = roleRepository.findById(roleId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Role not found with ID: " + roleId
                        )
                );


        // ---------------------------------------------
        // Update role name
        // ---------------------------------------------

        if (request.getRoleName() != null &&
                !request.getRoleName().trim().isEmpty()) {

            String newRoleName =
                    request.getRoleName().trim();

            // Only check duplicate if name changed
            if (!newRoleName.equalsIgnoreCase(
                    role.getRoleName())) {

                if (roleRepository
                        .existsByRoleNameIgnoreCase(
                                newRoleName)) {

                    throw new RuntimeException(
                            "Role already exists: "
                                    + newRoleName
                    );
                }

                role.setRoleName(newRoleName);
            }
        }


        // ---------------------------------------------
        // Update description
        // ---------------------------------------------

        if (request.getDescription() != null) {

            role.setDescription(
                    request.getDescription().trim()
            );
        }


        // ---------------------------------------------
        // Update active status
        // ---------------------------------------------

        if (request.getIsActive() != null) {

            role.setIsActive(
                    request.getIsActive()
            );
        }


        Role updatedRole =
                roleRepository.save(role);

        return convertToResponse(updatedRole);
    }


    // =====================================================
    // DEACTIVATE ROLE
    // =====================================================

    @Override
    public void deactivateRole(Long roleId) {

        Role role = roleRepository.findById(roleId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Role not found with ID: " + roleId
                        )
                );

        if (!Boolean.TRUE.equals(role.getIsActive())) {

            throw new RuntimeException(
                    "Role is already inactive"
            );
        }

        role.setIsActive(false);

        roleRepository.save(role);
    }


    // =====================================================
    // ACTIVATE ROLE
    // =====================================================

    @Override
    public void activateRole(Long roleId) {

        Role role = roleRepository.findById(roleId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Role not found with ID: " + roleId
                        )
                );

        if (Boolean.TRUE.equals(role.getIsActive())) {

            throw new RuntimeException(
                    "Role is already active"
            );
        }

        role.setIsActive(true);

        roleRepository.save(role);
    }


    // =====================================================
    // ENTITY → DTO
    // =====================================================

    private RoleResponseDTO convertToResponse(Role role) {

        return RoleResponseDTO.builder()
                .roleId(role.getRoleId())
                .roleName(role.getRoleName())
                .description(role.getDescription())
                .isActive(role.getIsActive())
                .build();
    }
}