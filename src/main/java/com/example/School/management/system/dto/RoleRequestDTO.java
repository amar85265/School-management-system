package com.example.School.management.system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoleRequestDTO {

    public static final String ADMIN = "ADMIN";
    public static final String PRINCIPAL = "PRINCIPAL";
    public static final String TEACHER = "TEACHER";
    public static final String STUDENT = "STUDENT";
    public static final String PARENT = "PARENT";
    public static final String ACCOUNTANT = "ACCOUNTANT";
    public static final String LIBRARIAN = "LIBRARIAN";
    public static final String RECEPTIONIST = "RECEPTIONIST";
    public static final String HR = "HR";
    public static final String TRANSPORT_MANAGER = "TRANSPORT_MANAGER";
    public static final String DRIVER = "DRIVER";
    public static final String ATTENDANCE_MANAGER = "ATTENDANCE_MANAGER";
    public static final String EXAM_COORDINATOR = "EXAM_COORDINATOR";
    public static final String SCHOOL_ADMIN = "SCHOOL_ADMIN";
    public static final String STAFF = "STAFF";

    @NotBlank(message = "Role name is required")
    @Size(
            min = 2,
            max = 50,
            message = "Role name must be between 2 and 50 characters"
    )
    private String roleName;

    @Size(
            max = 500,
            message = "Description cannot exceed 500 characters"
    )
    private String description;

    private Boolean isActive = true;
}