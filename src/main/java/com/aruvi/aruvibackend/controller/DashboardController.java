package com.aruvi.aruvibackend.controller;

import com.aruvi.aruvibackend.dto.DashboardSummaryResponse;
import com.aruvi.aruvibackend.service.DashboardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(
            DashboardService dashboardService
    ) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/admin/dashboard")
    public DashboardSummaryResponse summary() {

        return dashboardService.getSummary();

    }

}