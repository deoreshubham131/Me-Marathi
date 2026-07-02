package com.marathiudyojak.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CurrentUserResponse {

    private Long id;
    private String fullName;
    private String email;
    private String mobile;
    private List<String> roles;
    private List<String> permissions;
}
