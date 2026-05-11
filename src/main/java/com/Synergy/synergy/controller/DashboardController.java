package com.Synergy.synergy.controller;

import com.Synergy.synergy.dto.ApiResponse;
import com.Synergy.synergy.dto.dashboard.*;
import com.Synergy.synergy.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@Tag(name = "Dashboard", description = "Dashboard analytics APIs")
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/summary")
    @Operation(summary = "Get dashboard summary")
    public ResponseEntity<ApiResponse<DashboardSummaryResponse>>
    getDashboardSummary() {

        ApiResponse<DashboardSummaryResponse> response =
                dashboardService.getDashboardSummary();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/orders-by-date")
    @Operation(summary = "Get orders by date")
    public ResponseEntity<ApiResponse<List<OrdersByDateResponse>>>
    getOrdersByDate(

            @RequestParam(defaultValue = "7") int days
    ) {

        ApiResponse<List<OrdersByDateResponse>> response =
                dashboardService.getOrdersByDate(days);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/orders-by-status")
    @Operation(summary = "Get orders by status")
    public ResponseEntity<ApiResponse<List<OrderStatusCountResponse>>>
    getOrdersByStatus() {

        ApiResponse<List<OrderStatusCountResponse>> response =
                dashboardService.getOrdersByStatus();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/revenue-by-month")
    @Operation(summary = "Get revenue by month")
    public ResponseEntity<ApiResponse<List<RevenueByMonthResponse>>>
    getRevenueByMonth(

            @RequestParam(defaultValue = "6") int months
    ) {

        ApiResponse<List<RevenueByMonthResponse>> response =
                dashboardService.getRevenueByMonth(months);

        return ResponseEntity.ok(response);
    }
}