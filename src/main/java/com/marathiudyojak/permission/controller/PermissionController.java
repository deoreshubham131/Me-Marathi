package com.marathiudyojak.permission.controller;

import com.marathiudyojak.permission.dto.PermissionRequest;
import com.marathiudyojak.permission.dto.PermissionResponse;
import com.marathiudyojak.permission.service.PermissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/permissions")
@RequiredArgsConstructor
@CrossOrigin("*")
@PreAuthorize("hasRole('ADMIN')")
public class PermissionController {

    private final PermissionService permissionService;

    @PostMapping
    public ResponseEntity<PermissionResponse> createPermission(
            @RequestBody PermissionRequest request) {
        return ResponseEntity.ok(
                permissionService.createPermission(request)
        );
    }

    @GetMapping
    public ResponseEntity<List<PermissionResponse>> getAllPermissions() {
        return ResponseEntity.ok(
                permissionService.getAllPermissions()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<PermissionResponse> getPermissionById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                permissionService.getPermissionById(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<PermissionResponse> updatePermission(
            @PathVariable Long id,
            @RequestBody PermissionRequest request) {
        return ResponseEntity.ok(
                permissionService.updatePermission(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePermission(
            @PathVariable Long id) {
        permissionService.deletePermission(id);
        return ResponseEntity.ok("Permission deleted successfully.");
    }
}