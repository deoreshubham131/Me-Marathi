package com.marathiudyojak.permission.service.impl;

import com.marathiudyojak.permission.dto.PermissionRequest;
import com.marathiudyojak.permission.dto.PermissionResponse;
import com.marathiudyojak.permission.entity.Permission;
import com.marathiudyojak.permission.mapper.PermissionMapper;
import com.marathiudyojak.permission.repository.PermissionRepository;
import com.marathiudyojak.permission.service.PermissionService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PermissionServiceImpl implements PermissionService {

    private final PermissionRepository permissionRepository;
    private final PermissionMapper permissionMapper;

    @Override
    public PermissionResponse createPermission(PermissionRequest request) {

        if (permissionRepository.existsByPermissionName(request.getPermissionName())) {
            throw new RuntimeException("Permission already exists");
        }

        Permission permission = permissionMapper.toEntity(request);

        return permissionMapper.toResponse(
                permissionRepository.save(permission)
        );
    }

    @Override
    public List<PermissionResponse> getAllPermissions() {

        return permissionRepository.findAll()
                .stream()
                .map(permissionMapper::toResponse)
                .toList();
    }

    @Override
    public PermissionResponse getPermissionById(Long id) {

        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Permission not found"));

        return permissionMapper.toResponse(permission);
    }

    @Override
    public PermissionResponse updatePermission(Long id, PermissionRequest request) {

        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Permission not found"));

        permission.setPermissionName(request.getPermissionName());
        permission.setDescription(request.getDescription());
        permission.setActive(request.getActive());

        return permissionMapper.toResponse(
                permissionRepository.save(permission)
        );
    }

    @Override
    public void deletePermission(Long id) {

        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Permission not found"));

        permissionRepository.delete(permission);
    }
}