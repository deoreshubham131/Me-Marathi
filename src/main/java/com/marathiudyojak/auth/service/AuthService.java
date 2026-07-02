package com.marathiudyojak.auth.service;

import com.marathiudyojak.auth.dto.AuthResponse;
import com.marathiudyojak.auth.dto.LoginRequest;
import com.marathiudyojak.auth.dto.RegisterRequest;
import com.marathiudyojak.user.entity.User;

import java.util.Optional;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    User loadUserByEmail(String email);

    User save(User user);

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
