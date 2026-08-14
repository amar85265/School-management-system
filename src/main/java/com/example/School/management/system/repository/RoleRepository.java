package com.example.School.management.system.repository;

import com.example.School.management.system.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RoleRepository
        extends JpaRepository<Role, Long> {

    Optional<Role> findByRoleNameIgnoreCase(String roleName);

    boolean existsByRoleNameIgnoreCase(String roleName);

    List<Role> findByIsActiveTrue();

    List<Role> findByIsActiveFalse();
}