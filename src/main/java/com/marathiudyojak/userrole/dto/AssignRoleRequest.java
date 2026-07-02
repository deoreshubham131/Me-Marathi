package com.marathiudyojak.userrole.dto;

import lombok.Data;

@Data
public class AssignRoleRequest {

    private Long userId;
    private Long roleId;

}