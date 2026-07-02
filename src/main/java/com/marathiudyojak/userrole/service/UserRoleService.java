package com.marathiudyojak.userrole.service;

import com.marathiudyojak.userrole.dto.AssignRoleRequest;
import com.marathiudyojak.userrole.dto.UserRoleResponse;

import java.util.List;

public interface UserRoleService {

    UserRoleResponse assignRole(AssignRoleRequest request);

    UserRoleResponse getUserRole(Long userId);

    List<UserRoleResponse> getAllUserRoles();

    void removeUserRole(Long userId);

}