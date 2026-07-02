package com.marathiudyojak.rolepermission.controller;

import com.marathiudyojak.permission.dto.PermissionResponse;
import com.marathiudyojak.rolepermission.dto.AssignPermissionRequest;
import com.marathiudyojak.rolepermission.service.RolePermissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/role-permissions")
@RequiredArgsConstructor
@CrossOrigin("*")
@PreAuthorize("hasRole('ADMIN')")
public class RolePermissionController {

    private final RolePermissionService rolePermissionService;

    @PostMapping("/assign")
    public ResponseEntity<String> assignPermissions(
            @RequestBody AssignPermissionRequest request) {
        rolePermissionService.assignPermissions(request);
        return ResponseEntity.ok("Permissions assigned successfully.");
    }

    @GetMapping("/role/{roleId}")
    public ResponseEntity<List<PermissionResponse>> getPermissionsByRole(
            @PathVariable Long roleId) {
        return ResponseEntity.ok(
                rolePermissionService.getPermissionsByRole(roleId)
        );
    }

    @DeleteMapping("/{roleId}/{permissionId}")
    public ResponseEntity<String> removePermission(
            @PathVariable Long roleId,
            @PathVariable Long permissionId) {
        rolePermissionService.removePermission(roleId, permissionId);
        return ResponseEntity.ok("Permission removed successfully.");
    }
}