package com.marathiudyojak.user.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Data Transfer Object for returning user profile details securely.
 * Supports legacy `role` field as well as new `roles` and `permissions` lists.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private Long id;
    private String fullName;
    private String email;
    private String mobile;
    private String role; // For backward compatibility (returns first assigned role)
    private List<String> roles;
    private List<String> permissions;
    private String status;
    private boolean enabled;
    private LocalDateTime lastLogin;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
