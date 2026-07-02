package com.marathiudyojak.user.service;

import com.marathiudyojak.user.dto.UpdateUserRequest;
import com.marathiudyojak.user.dto.UserResponse;
import com.marathiudyojak.user.entity.User;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface UserService {

    List<UserResponse> getAllUsers();

    UserResponse getUserById(Long id);

    UserResponse updateUser(Long id, UpdateUserRequest request);

    void deleteUser(Long id);

    List<UserResponse> searchUsers(String keyword);

    Page<UserResponse> getUsers(int page, int size);

    // Methods to manage user activation/blocking
    UserResponse activateUser(Long id);
    UserResponse deactivateUser(Long id);
    UserResponse blockUser(Long id);
    UserResponse unblockUser(Long id);
}
