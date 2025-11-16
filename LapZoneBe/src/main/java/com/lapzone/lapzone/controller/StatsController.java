package com.lapzone.lapzone.controller;

import com.lapzone.lapzone.dto.ApiResponse;
import com.lapzone.lapzone.dto.DashboardStatsDto;
import com.lapzone.lapzone.dto.StatisticsDto;
import com.lapzone.lapzone.dto.StatisticsRequest;
import com.lapzone.lapzone.service.StatsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stats")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class StatsController {
    private final StatsService statsService;

    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<DashboardStatsDto>> getDashboardStats() {
        DashboardStatsDto stats = statsService.getDashboardStats();
        return ResponseEntity.ok(ApiResponse.success(stats));
    }

    @PostMapping("/statistics")
    public ResponseEntity<ApiResponse<StatisticsDto>> getStatistics(@RequestBody StatisticsRequest request) {
        StatisticsDto stats = statsService.getStatistics(request);
        return ResponseEntity.ok(ApiResponse.success(stats));
    }

    @GetMapping("/statistics")
    public ResponseEntity<ApiResponse<StatisticsDto>> getStatisticsByParams(
            @RequestParam(required = false) String period,
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) Integer month,
            @RequestParam(required = false) Integer day) {
        StatisticsRequest request = new StatisticsRequest();
        request.setPeriod(period);
        request.setYear(year);
        request.setMonth(month);
        request.setDay(day);
        StatisticsDto stats = statsService.getStatistics(request);
        return ResponseEntity.ok(ApiResponse.success(stats));
    }
}

