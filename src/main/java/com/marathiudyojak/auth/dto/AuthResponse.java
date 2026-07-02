package com.marathiudyojak.auth.dto;

import lombok.*;

import java.util.List;

/**
 * Data Transfer Object for authentication response containing JWT and user permissions.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {

    private String token;

    @Builder.Default
    private String type = "Bearer";

    private String message;

    private List<String> roles;
    private List<String> permissions;
}
