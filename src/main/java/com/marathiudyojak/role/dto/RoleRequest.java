package com.marathiudyojak.role.dto;

import lombok.Data;

@Data
public class RoleRequest {

    private String roleName;
    private String description;
    private Boolean active;

}