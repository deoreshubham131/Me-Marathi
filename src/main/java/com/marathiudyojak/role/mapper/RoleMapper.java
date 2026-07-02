package com.marathiudyojak.role.mapper;

import com.marathiudyojak.role.dto.RoleRequest;
import com.marathiudyojak.role.dto.RoleResponse;
import com.marathiudyojak.role.entity.Role;
import org.springframework.stereotype.Component;

@Component
public class RoleMapper {

    public Role toEntity(RoleRequest request) {

        return Role.builder()
                .roleName(request.getRoleName())
                .description(request.getDescription())
                .active(request.getActive())
                .build();
    }

    public RoleResponse toResponse(Role role) {

        return RoleResponse.builder()
                .id(role.getId())
                .roleName(role.getRoleName())
                .description(role.getDescription())
                .active(role.getActive())
                .createdAt(role.getCreatedAt())
                .updatedAt(role.getUpdatedAt())
                .build();
    }
}