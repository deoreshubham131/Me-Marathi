package com.marathiudyojak.user.entity;

import com.marathiudyojak.userrole.entity.UserRole;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * User Entity — maps to the `users` table.
 * Implements Spring Security UserDetails.
 * Authorities are derived from User → UserRole → Role → RolePermission → Permission chain.
 */
@Entity
@Table(name = "users")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, unique = true)
    private String mobile;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String status; // ACTIVE, PENDING, BLOCKED, INACTIVE

    @Column(nullable = false)
    private boolean enabled;

    @Column(name = "last_login")
    private LocalDateTime lastLogin;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // =====================================================================
    // RBAC: User -> UserRole -> Role -> RolePermission -> Permission
    // FetchType.EAGER ensures authorities are loaded when UserDetails is loaded
    // =====================================================================
    @OneToMany(mappedBy = "user", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @Builder.Default
    private List<UserRole> userRoles = new ArrayList<>();

    // =====================================================================
    // JPA Lifecycle
    // =====================================================================

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // =====================================================================
    // Spring Security: UserDetails Overrides
    // =====================================================================

    /**
     * Builds authorities from the full RBAC chain:
     *   - "ROLE_ADMIN" from role name
     *   - "USER_READ", "USER_WRITE" etc. from permissions
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        List<GrantedAuthority> authorities = new ArrayList<>();

        if (userRoles != null) {
            for (UserRole userRole : userRoles) {
                if (userRole.getRole() != null) {
                    // Add coarse-grained role authority (Spring prefix convention)
                    authorities.add(new SimpleGrantedAuthority(
                            "ROLE_" + userRole.getRole().getRoleName().toUpperCase()
                    ));

                    // Add fine-grained permission authorities
                    if (userRole.getRole().getRolePermissions() != null) {
                        userRole.getRole().getRolePermissions().forEach(rp -> {
                            if (rp.getPermission() != null && Boolean.TRUE.equals(rp.getPermission().getActive())) {
                                authorities.add(new SimpleGrantedAuthority(
                                        rp.getPermission().getPermissionName().toUpperCase()
                                ));
                            }
                        });
                    }
                }
            }
        }

        return authorities;
    }

    @Override
    public String getUsername() {
        // Email is used as the primary login identifier
        return email;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        // Account is locked when status is BLOCKED
        return !"BLOCKED".equalsIgnoreCase(status);
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }
}
