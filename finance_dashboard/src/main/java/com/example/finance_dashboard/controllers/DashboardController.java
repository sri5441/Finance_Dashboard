package com.example.finance_dashboard.controllers;

import com.example.finance_dashboard.Services.DashboardService;
import com.example.finance_dashboard.dtos.response.Dashboard.DashboardSummaryResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/summary")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_ANALYST','ROLE_VIEWER')")
    public ResponseEntity<DashboardSummaryResponseDto> getDashboardSummary(
            @RequestParam(defaultValue = "2026") int year) {
        DashboardSummaryResponseDto summary = dashboardService.getDashboardSummary(year);
        return ResponseEntity.ok(summary);
    }
}