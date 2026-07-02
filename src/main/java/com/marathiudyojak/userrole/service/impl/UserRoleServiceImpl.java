package com.marathiudyojak.userrole.service.impl;

import com.marathiudyojak.user.entity.User;
import com.marathiudyojak.user.repository.UserRepository;
import com.marathiudyojak.role.entity.Role;
import com.marathiudyojak.role.repository.RoleRepository;
import com.marathiudyojak.userrole.dto.AssignRoleRequest;
import com.marathiudyojak.userrole.dto.UserRoleResponse;
import com.marathiudyojak.userrole.entity.UserRole;
import com.marathiudyojak.userrole.repository.UserRoleRepository;
import com.marathiudyojak.userrole.service.UserRoleService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserRoleServiceImpl implements UserRoleService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;

    @Override
    public UserRoleResponse assignRole(AssignRoleRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new EntityNotFoundException("Role not found"));

        UserRole userRole = userRoleRepository.findByUser(user)
                .orElse(UserRole.builder().user(user).build());

        userRole.setRole(role);

        userRoleRepository.save(userRole);

        return UserRoleResponse.builder()
                .userId(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .roleId(role.getId())
                .roleName(role.getRoleName())
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public UserRoleResponse getUserRole(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        UserRole userRole = userRoleRepository.findByUser(user)
                .orElseThrow(() -> new EntityNotFoundException("Role not assigned"));

        return UserRoleResponse.builder()
                .userId(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .roleId(userRole.getRole().getId())
                .roleName(userRole.getRole().getRoleName())
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserRoleResponse> getAllUserRoles() {

        return userRoleRepository.findAll()
                .stream()
                .map(userRole -> UserRoleResponse.builder()
                        .userId(userRole.getUser().getId())
                        .fullName(userRole.getUser().getFullName())
                        .email(userRole.getUser().getEmail())
                        .roleId(userRole.getRole().getId())
                        .roleName(userRole.getRole().getRoleName())
                        .build())
                .toList();
    }

    @Override
    public void removeUserRole(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        UserRole userRole = userRoleRepository.findByUser(user)
                .orElseThrow(() -> new EntityNotFoundException("Role not assigned"));

        userRoleRepository.delete(userRole);
    }
}