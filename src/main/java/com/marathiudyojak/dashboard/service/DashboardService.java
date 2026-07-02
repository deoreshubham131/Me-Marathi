package com.marathiudyojak.dashboard.service;

import com.marathiudyojak.dashboard.dto.DashboardCountResponse;
import com.marathiudyojak.dashboard.dto.UserStatusResponse;
import com.marathiudyojak.dashboard.dto.MonthlyRegistrationResponse;
import com.marathiudyojak.user.dto.UserResponse;

import java.util.List;

public interface DashboardService {

    DashboardCountResponse getDashboardCounts();

    List<UserResponse> getRecentUsers();

    UserStatusResponse getUserStatus();

    List<MonthlyRegistrationResponse> getMonthlyRegistrations();
}
