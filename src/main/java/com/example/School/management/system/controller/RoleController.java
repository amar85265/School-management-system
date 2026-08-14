package com.example.School.management.system.controller;

import com.example.School.management.system.dto.RoleRequestDTO;
import com.example.School.management.system.dto.RoleResponseDTO;
import com.example.School.management.system.service.RoleService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;


    // =====================================================
    // CREATE ROLE
    // =====================================================

    @PostMapping
    public ResponseEntity<RoleResponseDTO> createRole(
            @Valid
            @RequestBody
            RoleRequestDTO request) {

        RoleResponseDTO response =
                roleService.createRole(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    // =====================================================
    // GET ALL ROLES
    // =====================================================

    @GetMapping
    public ResponseEntity<List<RoleResponseDTO>>
    getAllRoles() {

        return ResponseEntity.ok(
                roleService.getAllRoles()
        );
    }


    // =====================================================
    // GET ACTIVE ROLES
    // =====================================================

    @GetMapping("/active")
    public ResponseEntity<List<RoleResponseDTO>>
    getActiveRoles() {

        return ResponseEntity.ok(
                roleService.getActiveRoles()
        );
    }


    // =====================================================
    // GET ROLE BY ID
    // =====================================================

    @GetMapping("/{roleId}")
    public ResponseEntity<RoleResponseDTO>
    getRoleById(
            @PathVariable Long roleId) {

        return ResponseEntity.ok(
                roleService.getRoleById(roleId)
        );
    }


    // =====================================================
    // UPDATE ROLE
    // =====================================================

    @PutMapping("/{roleId}")
    public ResponseEntity<RoleResponseDTO>
    updateRole(
            @PathVariable Long roleId,

            @Valid
            @RequestBody
            RoleRequestDTO request) {

        return ResponseEntity.ok(
                roleService.updateRole(
                        roleId,
                        request
                )
        );
    }


    // =====================================================
    // DEACTIVATE ROLE
    // =====================================================

    @PatchMapping("/{roleId}/deactivate")
    public ResponseEntity<String>
    deactivateRole(
            @PathVariable Long roleId) {

        roleService.deactivateRole(roleId);

        return ResponseEntity.ok(
                "Role deactivated successfully"
        );
    }


    // =====================================================
    // ACTIVATE ROLE
    // =====================================================

    @PatchMapping("/{roleId}/activate")
    public ResponseEntity<String>
    activateRole(
            @PathVariable Long roleId) {

        roleService.activateRole(roleId);

        return ResponseEntity.ok(
                "Role activated successfully"
        );
    }
}