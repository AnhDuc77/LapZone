package com.lapzone.lapzone.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardStatsDto {
    private Long totalProducts;
    private Long totalOrders;
    private Long totalUsers;
    private BigDecimal monthlyRevenue;
    private BigDecimal totalRevenue;
    private Long pendingOrders;
    private Long processingOrders;
    private Long shippedOrders;
    private Long deliveredOrders;
    private Long cancelledOrders;
    private List<RecentOrderDto> recentOrders;
    private RevenueChartData revenueChartData;
    private OrderChartData orderChartData;
}

