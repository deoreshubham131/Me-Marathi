package com.marathiudyojak.auth.controller;

import com.marathiudyojak.auth.dto.AuthResponse;
import com.marathiudyojak.auth.dto.CurrentUserResponse;
import com.marathiudyojak.auth.dto.LoginRequest;
import com.marathiudyojak.auth.dto.RegisterRequest;
import com.marathiudyojak.auth.service.AuthService;
import com.marathiudyojak.common.dto.ApiResponse;
import com.marathiudyojak.user.entity.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller handling user authentication (registration, login, current user state).
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(@Valid @RequestBody RegisterRequest request) {
        AuthResponse authResponse = authService.register(request);
        return ResponseEntity.ok(
                ApiResponse.success("User registered successfully", authResponse)
        );
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse authResponse = authService.login(request);
        return ResponseEntity.ok(
                ApiResponse.success("Login successful", authResponse)
        );
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<CurrentUserResponse>> getCurrentUser(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(401).body(ApiResponse.failure("Unauthorized"));
        }

        User user = (User) authentication.getPrincipal();

        List<String> roles = user.getUserRoles().stream()
                .filter(ur -> ur.getRole() != null)
                .map(ur -> ur.getRole().getRoleName())
                .toList();

        List<String> permissions = user.getUserRoles().stream()
                .filter(ur -> ur.getRole() != null)
                .flatMap(ur -> ur.getRole().getRolePermissions().stream())
                .filter(rp -> rp.getPermission() != null)
                .map(rp -> rp.getPermission().getPermissionName())
                .distinct()
                .toList();

        CurrentUserResponse response = CurrentUserResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .mobile(user.getMobile())
                .roles(roles)
                .permissions(permissions)
                .build();

        return ResponseEntity.ok(
                ApiResponse.success("Current user fetched successfully", response)
        );
    }
}
