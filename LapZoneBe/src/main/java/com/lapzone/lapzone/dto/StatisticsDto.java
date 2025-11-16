package com.lapzone.lapzone.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StatisticsDto {
    private BigDecimal totalRevenue;
    private Long totalOrders;
    private Long totalProducts;
    private Long totalUsers;
    private BigDecimal averageOrderValue;
    private Long totalItemsSold;
    private Map<String, Long> ordersByStatus;
    private Map<String, BigDecimal> revenueByPeriod;
    private Map<String, Long> ordersByPeriod;
    private List<TopProductDto> topProducts;
    private List<TopBrandDto> topBrands;
    private List<TopCategoryDto> topCategories;
}

