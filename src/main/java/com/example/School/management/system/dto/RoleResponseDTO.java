package com.example.School.management.system.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoleResponseDTO {

    private Long roleId;

    private String roleName;

    private String description;

    private Boolean isActive;
}