package com.marathiudyojak.userrole.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserRoleResponse {

    private Long userId;
    private String fullName;
    private String email;

    private Long roleId;
    private String roleName;

}