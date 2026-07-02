package com.marathiudyojak.user.dto;

import lombok.Data;

@Data
public class UpdateUserRequest {

    private String fullName;
    private String mobile;
    private String status;
}
