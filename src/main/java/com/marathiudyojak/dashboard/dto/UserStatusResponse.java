package com.marathiudyojak.dashboard.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserStatusResponse {

    private long activeUsers;
    private long inactiveUsers;
    private long adminUsers;
    private long normalUsers;
}
