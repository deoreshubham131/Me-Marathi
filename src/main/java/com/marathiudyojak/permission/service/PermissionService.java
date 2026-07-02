package com.marathiudyojak.permission.service;

import com.marathiudyojak.permission.dto.PermissionRequest;
import com.marathiudyojak.permission.dto.PermissionResponse;

import java.util.List;

public interface PermissionService {

    PermissionResponse createPermission(PermissionRequest request);

    List<PermissionResponse> getAllPermissions();

    PermissionResponse getPermissionById(Long id);

    PermissionResponse updatePermission(Long id, PermissionRequest request);

    void deletePermission(Long id);
}