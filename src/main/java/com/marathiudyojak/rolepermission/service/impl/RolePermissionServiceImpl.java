package com.marathiudyojak.rolepermission.service.impl;

import com.marathiudyojak.permission.dto.PermissionResponse;
import com.marathiudyojak.permission.entity.Permission;
import com.marathiudyojak.permission.mapper.PermissionMapper;
import com.marathiudyojak.permission.repository.PermissionRepository;
import com.marathiudyojak.role.entity.Role;
import com.marathiudyojak.role.repository.RoleRepository;
import com.marathiudyojak.rolepermission.dto.AssignPermissionRequest;
import com.marathiudyojak.rolepermission.entity.RolePermission;
import com.marathiudyojak.rolepermission.repository.RolePermissionRepository;
import com.marathiudyojak.rolepermission.service.RolePermissionService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RolePermissionServiceImpl implements RolePermissionService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final RolePermissionRepository rolePermissionRepository;
    private final PermissionMapper permissionMapper;

    @Override
    public void assignPermissions(AssignPermissionRequest request) {

        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new EntityNotFoundException("Role not found"));

        for (Long permissionId : request.getPermissionIds()) {

            Permission permission = permissionRepository.findById(permissionId)
                    .orElseThrow(() -> new EntityNotFoundException("Permission not found"));

            if (!rolePermissionRepository.existsByRoleAndPermission(role, permission)) {

                RolePermission rolePermission = RolePermission.builder()
                        .role(role)
                        .permission(permission)
                        .build();

                rolePermissionRepository.save(rolePermission);
            }
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<PermissionResponse> getPermissionsByRole(Long roleId) {

        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new EntityNotFoundException("Role not found"));

        return rolePermissionRepository.findByRole(role)
                .stream()
                .map(RolePermission::getPermission)
                .map(permissionMapper::toResponse)
                .toList();
    }

    @Override
    public void removePermission(Long roleId, Long permissionId) {

        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new EntityNotFoundException("Role not found"));

        Permission permission = permissionRepository.findById(permissionId)
                .orElseThrow(() -> new EntityNotFoundException("Permission not found"));

        RolePermission rolePermission = rolePermissionRepository
                .findByRoleAndPermission(role, permission)
                .orElseThrow(() -> new EntityNotFoundException("Role-Permission mapping not found"));

        rolePermissionRepository.delete(rolePermission);
    }
}