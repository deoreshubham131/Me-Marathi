package com.marathiudyojak.user.controller;

import com.marathiudyojak.common.dto.ApiResponse;
import com.marathiudyojak.user.dto.UpdateUserRequest;
import com.marathiudyojak.user.dto.UserResponse;
import com.marathiudyojak.user.entity.User;
import com.marathiudyojak.user.mapper.UserMapper;
import com.marathiudyojak.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller exposing user management endpoints (requires role-based or permission-based authorization).
 */
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin("*")
public class UserController {

    private final UserMapper userMapper;
    private final UserService userService;

    /**
     * Logged-in user's profile.
     * Accessible by any authenticated user.
     */
    @GetMapping("/profile")
    public ResponseEntity<ApiResponse<UserResponse>> getProfile(@AuthenticationPrincipal User currentUser) {
        UserResponse response = userMapper.toResponse(currentUser);
        return ResponseEntity.ok(
                ApiResponse.success("Profile details fetched successfully", response)
        );
    }

    /**
     * Get All Users.
     * Requires ADMIN role or USER_READ permission.
     */
    @GetMapping
    @PreAuthorize("hasRole('ADMIN') or hasAuthority('USER_READ')")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers() {
        List<UserResponse> users = userService.getAllUsers();
        return ResponseEntity.ok(
                ApiResponse.success("Users fetched successfully", users)
        );
    }

    /**
     * Get User By Id.
     * Requires ADMIN role or USER_READ permission.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasAuthority('USER_READ')")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(@PathVariable Long id) {
        UserResponse user = userService.getUserById(id);
        return ResponseEntity.ok(
                ApiResponse.success("User fetched successfully", user)
        );
    }

    /**
     * Update User.
     * Requires ADMIN role or USER_WRITE permission.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasAuthority('USER_WRITE')")
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(
            @PathVariable Long id,
            @RequestBody UpdateUserRequest request) {
        UserResponse response = userService.updateUser(id, request);
        return ResponseEntity.ok(
                ApiResponse.success("User updated successfully", response)
        );
    }

    /**
     * Delete User.
     * Requires ADMIN role.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(
                ApiResponse.success("User deleted successfully", "SUCCESS")
        );
    }

    /**
     * Search Users by keyword.
     * Requires ADMIN role.
     */
    @GetMapping("/search")
    @PreAuthorize("hasRole('ADMIN') or hasAuthority('USER_READ')")
    public ResponseEntity<ApiResponse<List<UserResponse>>> searchUsers(@RequestParam String keyword) {
        List<UserResponse> users = userService.searchUsers(keyword);
        return ResponseEntity.ok(
                ApiResponse.success("Users fetched successfully", users)
        );
    }

    /**
     * Paginated retrieval of users.
     * Requires ADMIN role.
     */
    @GetMapping("/page")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<UserResponse>> getUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(userService.getUsers(page, size));
    }

    /**
     * Activate a user.
     * Requires ADMIN role.
     */
    @PutMapping("/{id}/activate")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<UserResponse>> activateUser(@PathVariable Long id) {
        UserResponse response = userService.activateUser(id);
        return ResponseEntity.ok(
                ApiResponse.success("User activated successfully", response)
        );
    }

    /**
     * Deactivate a user.
     * Requires ADMIN role.
     */
    @PutMapping("/{id}/deactivate")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<UserResponse>> deactivateUser(@PathVariable Long id) {
        UserResponse response = userService.deactivateUser(id);
        return ResponseEntity.ok(
                ApiResponse.success("User deactivated successfully", response)
        );
    }

    /**
     * Block a user.
     * Requires ADMIN role.
     */
    @PutMapping("/{id}/block")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<UserResponse>> blockUser(@PathVariable Long id) {
        UserResponse response = userService.blockUser(id);
        return ResponseEntity.ok(
                ApiResponse.success("User blocked successfully", response)
        );
    }

    /**
     * Unblock a user.
     * Requires ADMIN role.
     */
    @PutMapping("/{id}/unblock")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<UserResponse>> unblockUser(@PathVariable Long id) {
        UserResponse response = userService.unblockUser(id);
        return ResponseEntity.ok(
                ApiResponse.success("User unblocked successfully", response)
        );
    }
}
