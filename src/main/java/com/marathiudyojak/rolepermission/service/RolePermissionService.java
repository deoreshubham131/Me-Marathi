package com.marathiudyojak.rolepermission.service;

import com.marathiudyojak.permission.dto.PermissionResponse;
import com.marathiudyojak.rolepermission.dto.AssignPermissionRequest;

import java.util.List;

public interface RolePermissionService {

    void assignPermissions(AssignPermissionRequest request);

    List<PermissionResponse> getPermissionsByRole(Long roleId);

    void removePermission(Long roleId, Long permissionId);

}