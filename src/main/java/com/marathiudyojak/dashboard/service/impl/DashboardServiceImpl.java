package com.marathiudyojak.dashboard.service.impl;

import com.marathiudyojak.dashboard.dto.DashboardCountResponse;
import com.marathiudyojak.dashboard.dto.MonthlyRegistrationResponse;
import com.marathiudyojak.dashboard.dto.UserStatusResponse;
import com.marathiudyojak.dashboard.service.DashboardService;
import com.marathiudyojak.user.dto.UserResponse;
import com.marathiudyojak.user.mapper.UserMapper;
import com.marathiudyojak.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DashboardServiceImpl implements DashboardService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public DashboardCountResponse getDashboardCounts() {
        long totalUsers = userRepository.count();
        long activeUsers = userRepository.countByStatus("ACTIVE");
        long inactiveUsers = userRepository.countByStatus("INACTIVE") + userRepository.countByStatus("BLOCKED");
        
        long adminUsers = userRepository.countByRoleName("ADMIN") + userRepository.countByRoleName("ROLE_ADMIN");
        long normalUsers = userRepository.countByRoleName("USER") + userRepository.countByRoleName("ROLE_USER");

        LocalDate today = LocalDate.now();
        long todayRegistrations = userRepository.countByCreatedAtBetween(
                today.atStartOfDay(),
                today.plusDays(1).atStartOfDay()
        );

        return DashboardCountResponse.builder()
                .totalUsers(totalUsers)
                .activeUsers(activeUsers)
                .inactiveUsers(inactiveUsers)
                .adminUsers(adminUsers)
                .normalUsers(normalUsers)
                .todayRegistrations(todayRegistrations)
                .build();
    }

    @Override
    public List<UserResponse> getRecentUsers() {
        return userRepository
                .findAllByOrderByCreatedAtDesc(PageRequest.of(0, 5))
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }

    @Override
    public UserStatusResponse getUserStatus() {
        long activeUsers = userRepository.countByStatus("ACTIVE");
        long inactiveUsers = userRepository.countByStatus("INACTIVE") + userRepository.countByStatus("BLOCKED");
        
        long adminUsers = userRepository.countByRoleName("ADMIN") + userRepository.countByRoleName("ROLE_ADMIN");
        long normalUsers = userRepository.countByRoleName("USER") + userRepository.countByRoleName("ROLE_USER");

        return UserStatusResponse.builder()
                .activeUsers(activeUsers)
                .inactiveUsers(inactiveUsers)
                .adminUsers(adminUsers)
                .normalUsers(normalUsers)
                .build();
    }

    @Override
    public List<MonthlyRegistrationResponse> getMonthlyRegistrations() {
        List<Object[]> data = userRepository.getMonthlyRegistrations();
        List<MonthlyRegistrationResponse> response = new ArrayList<>();

        for (Object[] row : data) {
            response.add(
                    MonthlyRegistrationResponse.builder()
                            .month(row[0] != null ? row[0].toString() : "UNKNOWN")
                            .count(row[1] != null ? ((Number) row[1]).longValue() : 0L)
                            .build()
            );
        }

        return response;
    }
}
