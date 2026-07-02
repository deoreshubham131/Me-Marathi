package com.marathiudyojak.user.repository;

import com.marathiudyojak.user.entity.User;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    Optional<User> findByMobile(String mobile);

    boolean existsByEmail(String email);

    boolean existsByMobile(String mobile);

    List<User> findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
            String fullName,
            String email
    );

    long countByStatus(String status);

    @Query("SELECT COUNT(u) FROM User u JOIN u.userRoles ur JOIN ur.role r WHERE r.roleName = :roleName")
    long countByRoleName(@Param("roleName") String roleName);

    long countByCreatedAtBetween(
            LocalDateTime start,
            LocalDateTime end
    );

    List<User> findAllByOrderByCreatedAtDesc(Pageable pageable);

    @Query(value = """
            SELECT
                MONTHNAME(created_at) AS month,
                COUNT(*) AS total
            FROM users
            GROUP BY MONTH(created_at), MONTHNAME(created_at)
            ORDER BY MONTH(created_at)
            """, nativeQuery = true)
    List<Object[]> getMonthlyRegistrations();
}
