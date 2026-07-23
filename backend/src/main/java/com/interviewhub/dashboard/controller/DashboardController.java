package com.interviewhub.dashboard.controller;

import com.interviewhub.dashboard.dto.response.DashboardResponse;
import com.interviewhub.dashboard.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/api/v1/dashboard")
    public DashboardResponse getDashboard() {
        return dashboardService.getDashboard();
    }
}
