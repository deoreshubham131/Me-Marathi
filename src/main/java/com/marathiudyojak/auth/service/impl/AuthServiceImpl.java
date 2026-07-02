package com.marathiudyojak.auth.service.impl;

import com.marathiudyojak.auth.dto.AuthResponse;
import com.marathiudyojak.auth.dto.LoginRequest;
import com.marathiudyojak.auth.dto.RegisterRequest;
import com.marathiudyojak.auth.service.AuthService;
import com.marathiudyojak.role.entity.Role;
import com.marathiudyojak.role.repository.RoleRepository;
import com.marathiudyojak.security.JwtService;
import com.marathiudyojak.user.entity.User;
import com.marathiudyojak.user.mapper.UserMapper;
import com.marathiudyojak.user.repository.UserRepository;
import com.marathiudyojak.userrole.entity.UserRole;
import com.marathiudyojak.userrole.repository.UserRoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    @Override
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email is already in use");
        }

        if (userRepository.existsByMobile(request.getMobile())) {
            throw new RuntimeException("Mobile number is already in use");
        }

        User user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        User savedUser = userRepository.save(user);

        // Assign default USER role
        Role defaultRole = roleRepository.findByRoleName("USER")
                .orElseGet(() -> roleRepository.findByRoleName("ROLE_USER")
                .orElseGet(() -> {
                    Role newRole = Role.builder()
                            .roleName("USER")
                            .description("Default User Role")
                            .active(true)
                            .build();
                    return roleRepository.save(newRole);
                }));

        UserRole userRole = UserRole.builder()
                .user(savedUser)
                .role(defaultRole)
                .build();
        userRoleRepository.save(userRole);

        // Refresh the saved user so that userRoles list is populated (since we mapped it)
        savedUser.getUserRoles().add(userRole);

        String token = jwtService.generateToken(savedUser);

        List<String> roles = List.of(defaultRole.getRoleName());
        List<String> permissions = new ArrayList<>();

        return AuthResponse.builder()
                .token(token)
                .message("User Registered Successfully")
                .roles(roles)
                .permissions(permissions)
                .build();
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + request.getEmail()));

        String token = jwtService.generateToken(user);

        // Load roles and permissions
        List<String> roles = user.getUserRoles().stream()
                .filter(ur -> ur.getRole() != null)
                .map(ur -> ur.getRole().getRoleName())
                .toList();

        List<String> permissions = user.getUserRoles().stream()
                .filter(ur -> ur.getRole() != null)
                .flatMap(ur -> ur.getRole().getRolePermissions().stream())
                .filter(rp -> rp.getPermission() != null)
                .map(rp -> rp.getPermission().getPermissionName())
                .distinct()
                .toList();

        return AuthResponse.builder()
                .token(token)
                .message("Login Successful")
                .roles(roles)
                .permissions(permissions)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public User loadUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));
    }

    @Override
    public User save(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
}
