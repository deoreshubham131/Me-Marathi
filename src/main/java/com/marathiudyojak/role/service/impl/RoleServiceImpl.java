package com.marathiudyojak.role.service.impl;

import com.marathiudyojak.role.dto.RoleRequest;
import com.marathiudyojak.role.dto.RoleResponse;
import com.marathiudyojak.role.entity.Role;
import com.marathiudyojak.role.mapper.RoleMapper;
import com.marathiudyojak.role.repository.RoleRepository;
import com.marathiudyojak.role.service.RoleService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    @Override
    public RoleResponse createRole(RoleRequest request) {

        if (roleRepository.existsByRoleName(request.getRoleName())) {
            throw new RuntimeException("Role already exists");
        }

        Role role = roleMapper.toEntity(request);

        return roleMapper.toResponse(
                roleRepository.save(role)
        );
    }

    @Override
    public List<RoleResponse> getAllRoles() {

        return roleRepository.findAll()
                .stream()
                .map(roleMapper::toResponse)
                .toList();
    }

    @Override
    public RoleResponse getRoleById(Long id) {

        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Role not found"));

        return roleMapper.toResponse(role);
    }

    @Override
    public RoleResponse updateRole(Long id, RoleRequest request) {

        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Role not found"));

        role.setRoleName(request.getRoleName());
        role.setDescription(request.getDescription());
        role.setActive(request.getActive());

        return roleMapper.toResponse(
                roleRepository.save(role)
        );
    }

    @Override
    public void deleteRole(Long id) {

        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Role not found"));

        roleRepository.delete(role);
    }
}