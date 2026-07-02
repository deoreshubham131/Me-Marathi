package com.marathiudyojak.dashboard.controller;

import com.marathiudyojak.dashboard.dto.DashboardCountResponse;
import com.marathiudyojak.dashboard.dto.MonthlyRegistrationResponse;
import com.marathiudyojak.dashboard.dto.UserStatusResponse;
import com.marathiudyojak.dashboard.service.DashboardService;
import com.marathiudyojak.user.dto.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@CrossOrigin("*")
@PreAuthorize("hasRole('ADMIN')")
public class DashboardController {

    private final DashboardService dashboardService;

    // Dashboard Counts
    @GetMapping("/counts")
    public ResponseEntity<DashboardCountResponse> getCounts() {
        return ResponseEntity.ok(dashboardService.getDashboardCounts());
    }

    // Recent Users
    @GetMapping("/recent-users")
    public ResponseEntity<List<UserResponse>> getRecentUsers() {
        return ResponseEntity.ok(
                dashboardService.getRecentUsers()
        );
    }

    // User Status
    @GetMapping("/user-status")
    public ResponseEntity<UserStatusResponse> getUserStatus() {
        return ResponseEntity.ok(
                dashboardService.getUserStatus()
        );
    }

    // Monthly Registrations
    @GetMapping("/monthly-registrations")
    public ResponseEntity<List<MonthlyRegistrationResponse>> getMonthlyRegistrations() {
        return ResponseEntity.ok(
                dashboardService.getMonthlyRegistrations()
        );
    }
}
