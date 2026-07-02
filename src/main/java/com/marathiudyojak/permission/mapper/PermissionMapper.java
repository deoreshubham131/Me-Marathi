package com.marathiudyojak.permission.mapper;

import com.marathiudyojak.permission.dto.PermissionRequest;
import com.marathiudyojak.permission.dto.PermissionResponse;
import com.marathiudyojak.permission.entity.Permission;
import org.springframework.stereotype.Component;

@Component
public class PermissionMapper {

    public Permission toEntity(PermissionRequest request) {

        return Permission.builder()
                .permissionName(request.getPermissionName())
                .description(request.getDescription())
                .active(request.getActive())
                .build();
    }

    public PermissionResponse toResponse(Permission permission) {

        return PermissionResponse.builder()
                .id(permission.getId())
                .permissionName(permission.getPermissionName())
                .description(permission.getDescription())
                .active(permission.getActive())
                .createdAt(permission.getCreatedAt())
                .updatedAt(permission.getUpdatedAt())
                .build();
    }
}