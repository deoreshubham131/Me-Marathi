package com.marathiudyojak.permission.dto;

import lombok.Data;

@Data
public class PermissionRequest {

    private String permissionName;
    private String description;
    private Boolean active;

}