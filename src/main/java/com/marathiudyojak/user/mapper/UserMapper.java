package com.marathiudyojak.user.mapper;

import com.marathiudyojak.auth.dto.RegisterRequest;
import com.marathiudyojak.user.dto.UserResponse;
import com.marathiudyojak.user.entity.User;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

/**
 * Mapper component to map between User Entity and DTOs.
 */
@Component
public class UserMapper {

    /**
     * Converts a User entity to a UserResponse DTO.
     */
    public UserResponse toResponse(User user) {
        if (user == null) {
            return null;
        }

        List<String> rolesList = Collections.emptyList();
        List<String> permissionsList = Collections.emptyList();

        if (user.getUserRoles() != null) {
            rolesList = user.getUserRoles().stream()
                    .filter(ur -> ur.getRole() != null)
                    .map(ur -> ur.getRole().getRoleName())
                    .toList();

            permissionsList = user.getUserRoles().stream()
                    .filter(ur -> ur.getRole() != null)
                    .flatMap(ur -> ur.getRole().getRolePermissions().stream())
                    .filter(rp -> rp.getPermission() != null)
                    .map(rp -> rp.getPermission().getPermissionName())
                    .distinct()
                    .toList();
        }

        String primaryRole = rolesList.isEmpty() ? null : rolesList.get(0);

        return UserResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .mobile(user.getMobile())
                .role(primaryRole) // for backward compatibility
                .roles(rolesList)
                .permissions(permissionsList)
                .status(user.getStatus())
                .enabled(user.isEnabled())
                .lastLogin(user.getLastLogin())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }

    /**
     * Converts a RegisterRequest DTO to a User entity.
     */
    public User toEntity(RegisterRequest request) {
        if (request == null) {
            return null;
        }
        return User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .mobile(request.getMobile())
                .password(request.getPassword())
                .status("ACTIVE")
                .enabled(true)
                .build();
    }
}
