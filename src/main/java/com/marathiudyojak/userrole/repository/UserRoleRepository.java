package com.marathiudyojak.userrole.repository;

import com.marathiudyojak.user.entity.User;
import com.marathiudyojak.role.entity.Role;
import com.marathiudyojak.userrole.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole, Long> {

    Optional<UserRole> findByUser(User user);

    List<UserRole> findByRole(Role role);

    boolean existsByUser(User user);
}