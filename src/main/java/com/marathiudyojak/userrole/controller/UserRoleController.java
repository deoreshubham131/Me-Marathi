package com.marathiudyojak.userrole.controller;

import com.marathiudyojak.userrole.dto.AssignRoleRequest;
import com.marathiudyojak.userrole.dto.UserRoleResponse;
import com.marathiudyojak.userrole.service.UserRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user-roles")
@RequiredArgsConstructor
@CrossOrigin("*")
@PreAuthorize("hasRole('ADMIN')")
public class UserRoleController {

    private final UserRoleService userRoleService;

    @PostMapping("/assign")
    public ResponseEntity<UserRoleResponse> assignRole(
            @RequestBody AssignRoleRequest request) {
        return ResponseEntity.ok(
                userRoleService.assignRole(request)
        );
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<UserRoleResponse> getUserRole(
            @PathVariable Long userId) {
        return ResponseEntity.ok(
                userRoleService.getUserRole(userId)
        );
    }

    @GetMapping
    public ResponseEntity<List<UserRoleResponse>> getAllUserRoles() {
        return ResponseEntity.ok(
                userRoleService.getAllUserRoles()
        );
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<String> removeUserRole(
            @PathVariable Long userId) {
        userRoleService.removeUserRole(userId);
        return ResponseEntity.ok("User role removed successfully.");
    }
}