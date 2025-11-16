package com.lapzone.lapzone.service;

import com.lapzone.lapzone.dto.*;
import com.lapzone.lapzone.entity.Order;
import com.lapzone.lapzone.entity.Product;
import com.lapzone.lapzone.entity.User;
import com.lapzone.lapzone.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StatsService {
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final OrderItemRepository orderItemRepository;
    private final BrandRepository brandRepository;
    private final CategoryRepository categoryRepository;

    @Transactional(readOnly = true)
    public DashboardStatsDto getDashboardStats() {
        DashboardStatsDto stats = new DashboardStatsDto();
        
        // Basic counts
        stats.setTotalProducts(productRepository.count());
        stats.setTotalOrders(orderRepository.count());
        stats.setTotalUsers(userRepository.count());
        
        // Monthly revenue (current month)
        LocalDate now = LocalDate.now();
        LocalDateTime startOfMonth = now.withDayOfMonth(1).atStartOfDay();
        LocalDateTime endOfMonth = now.withDayOfMonth(now.lengthOfMonth()).atTime(23, 59, 59);
        
        BigDecimal monthlyRevenue = orderRepository.findAll().stream()
                .filter(order -> {
                    LocalDateTime createdAt = order.getCreatedAt();
                    return createdAt != null && 
                           createdAt.isAfter(startOfMonth) && 
                           createdAt.isBefore(endOfMonth) &&
                           order.getStatus() != Order.OrderStatus.CANCELLED;
                })
                .map(Order::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        stats.setMonthlyRevenue(monthlyRevenue);
        
        // Total revenue
        BigDecimal totalRevenue = orderRepository.findAll().stream()
                .filter(order -> order.getStatus() != Order.OrderStatus.CANCELLED)
                .map(Order::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        stats.setTotalRevenue(totalRevenue);
        
        // Orders by status
        List<Order> allOrders = orderRepository.findAll();
        stats.setPendingOrders(allOrders.stream().filter(o -> o.getStatus() == Order.OrderStatus.PENDING).count());
        stats.setProcessingOrders(allOrders.stream().filter(o -> o.getStatus() == Order.OrderStatus.PROCESSING).count());
        stats.setShippedOrders(allOrders.stream().filter(o -> o.getStatus() == Order.OrderStatus.SHIPPED).count());
        stats.setDeliveredOrders(allOrders.stream().filter(o -> o.getStatus() == Order.OrderStatus.DELIVERED).count());
        stats.setCancelledOrders(allOrders.stream().filter(o -> o.getStatus() == Order.OrderStatus.CANCELLED).count());
        
        // Recent orders (last 5)
        List<Order> recentOrdersList = orderRepository.findAll().stream()
                .sorted(Comparator.comparing(Order::getCreatedAt).reversed())
                .limit(5)
                .collect(Collectors.toList());
        
        List<RecentOrderDto> recentOrders = recentOrdersList.stream()
                .map(order -> {
                    RecentOrderDto dto = new RecentOrderDto();
                    dto.setId(order.getId());
                    dto.setOrderNumber(order.getOrderNumber());
                    dto.setTotal(order.getTotal());
                    dto.setStatus(order.getStatus().toString());
                    dto.setCreatedAt(order.getCreatedAt());
                    if (order.getUser() != null) {
                        dto.setCustomerName(order.getUser().getName());
                    }
                    return dto;
                })
                .collect(Collectors.toList());
        stats.setRecentOrders(recentOrders);
        
        // Revenue chart data (last 6 months)
        RevenueChartData revenueChart = new RevenueChartData();
        List<String> revenueLabels = new ArrayList<>();
        List<BigDecimal> revenueValues = new ArrayList<>();
        
        for (int i = 5; i >= 0; i--) {
            YearMonth month = YearMonth.now().minusMonths(i);
            LocalDateTime monthStart = month.atDay(1).atStartOfDay();
            LocalDateTime monthEnd = month.atEndOfMonth().atTime(23, 59, 59);
            
            BigDecimal monthRevenue = orderRepository.findAll().stream()
                    .filter(order -> {
                        LocalDateTime createdAt = order.getCreatedAt();
                        return createdAt != null && 
                               createdAt.isAfter(monthStart) && 
                               createdAt.isBefore(monthEnd) &&
                               order.getStatus() != Order.OrderStatus.CANCELLED;
                    })
                    .map(Order::getTotal)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            
            revenueLabels.add(month.getMonth().toString().substring(0, 3) + " " + month.getYear());
            revenueValues.add(monthRevenue);
        }
        revenueChart.setLabels(revenueLabels);
        revenueChart.setValues(revenueValues);
        stats.setRevenueChartData(revenueChart);
        
        // Order chart data (last 6 months)
        OrderChartData orderChart = new OrderChartData();
        List<String> orderLabels = new ArrayList<>();
        List<Long> orderValues = new ArrayList<>();
        
        for (int i = 5; i >= 0; i--) {
            YearMonth month = YearMonth.now().minusMonths(i);
            LocalDateTime monthStart = month.atDay(1).atStartOfDay();
            LocalDateTime monthEnd = month.atEndOfMonth().atTime(23, 59, 59);
            
            long monthOrders = orderRepository.findAll().stream()
                    .filter(order -> {
                        LocalDateTime createdAt = order.getCreatedAt();
                        return createdAt != null && 
                               createdAt.isAfter(monthStart) && 
                               createdAt.isBefore(monthEnd);
                    })
                    .count();
            
            orderLabels.add(month.getMonth().toString().substring(0, 3) + " " + month.getYear());
            orderValues.add(monthOrders);
        }
        orderChart.setLabels(orderLabels);
        orderChart.setValues(orderValues);
        stats.setOrderChartData(orderChart);
        
        return stats;
    }

    @Transactional(readOnly = true)
    public StatisticsDto getStatistics(StatisticsRequest request) {
        StatisticsDto stats = new StatisticsDto();
        
        LocalDateTime startDate = null;
        LocalDateTime endDate = null;
        
        // Determine date range based on period
        if (request.getPeriod() != null) {
            LocalDate now = LocalDate.now();
            switch (request.getPeriod().toLowerCase()) {
                case "day":
                    if (request.getDay() != null && request.getMonth() != null && request.getYear() != null) {
                        startDate = LocalDate.of(request.getYear(), request.getMonth(), request.getDay()).atStartOfDay();
                        endDate = startDate.plusDays(1).minusSeconds(1);
                    } else {
                        startDate = now.atStartOfDay();
                        endDate = now.atTime(23, 59, 59);
                    }
                    break;
                case "month":
                    if (request.getMonth() != null && request.getYear() != null) {
                        YearMonth yearMonth = YearMonth.of(request.getYear(), request.getMonth());
                        startDate = yearMonth.atDay(1).atStartOfDay();
                        endDate = yearMonth.atEndOfMonth().atTime(23, 59, 59);
                    } else {
                        YearMonth currentMonth = YearMonth.now();
                        startDate = currentMonth.atDay(1).atStartOfDay();
                        endDate = currentMonth.atEndOfMonth().atTime(23, 59, 59);
                    }
                    break;
                case "year":
                    if (request.getYear() != null) {
                        startDate = LocalDate.of(request.getYear(), 1, 1).atStartOfDay();
                        endDate = LocalDate.of(request.getYear(), 12, 31).atTime(23, 59, 59);
                    } else {
                        int currentYear = now.getYear();
                        startDate = LocalDate.of(currentYear, 1, 1).atStartOfDay();
                        endDate = LocalDate.of(currentYear, 12, 31).atTime(23, 59, 59);
                    }
                    break;
            }
        } else if (request.getStartDate() != null && request.getEndDate() != null) {
            startDate = request.getStartDate().atStartOfDay();
            endDate = request.getEndDate().atTime(23, 59, 59);
        }
        
        // Create final copies for lambda expression
        final LocalDateTime finalStartDate = startDate;
        final LocalDateTime finalEndDate = endDate;
        
        // Filter orders by date range
        List<Order> filteredOrders = orderRepository.findAll().stream()
                .filter(order -> {
                    if (finalStartDate == null || finalEndDate == null) return true;
                    LocalDateTime createdAt = order.getCreatedAt();
                    return createdAt != null && 
                           createdAt.isAfter(finalStartDate) && 
                           createdAt.isBefore(finalEndDate);
                })
                .collect(Collectors.toList());
        
        // Calculate statistics
        List<Order> completedOrders = filteredOrders.stream()
                .filter(order -> order.getStatus() != Order.OrderStatus.CANCELLED)
                .collect(Collectors.toList());
        
        BigDecimal totalRevenue = completedOrders.stream()
                .map(Order::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        stats.setTotalRevenue(totalRevenue);
        
        stats.setTotalOrders((long) filteredOrders.size());
        stats.setTotalProducts(productRepository.count());
        stats.setTotalUsers(userRepository.count());
        
        if (!completedOrders.isEmpty()) {
            stats.setAverageOrderValue(totalRevenue.divide(BigDecimal.valueOf(completedOrders.size()), 2, java.math.RoundingMode.HALF_UP));
        } else {
            stats.setAverageOrderValue(BigDecimal.ZERO);
        }
        
        // Total items sold
        long totalItemsSold = completedOrders.stream()
                .flatMap(order -> order.getItems() != null ? order.getItems().stream() : java.util.stream.Stream.empty())
                .mapToLong(item -> item.getQuantity() != null ? item.getQuantity() : 0L)
                .sum();
        stats.setTotalItemsSold(totalItemsSold);
        
        // Orders by status
        Map<String, Long> ordersByStatus = new HashMap<>();
        for (Order.OrderStatus status : Order.OrderStatus.values()) {
            long count = filteredOrders.stream()
                    .filter(order -> order.getStatus() == status)
                    .count();
            ordersByStatus.put(status.toString(), count);
        }
        stats.setOrdersByStatus(ordersByStatus);
        
        // Revenue by period
        Map<String, BigDecimal> revenueByPeriod = new LinkedHashMap<>();
        Map<String, Long> ordersByPeriod = new LinkedHashMap<>();
        
        if ("day".equals(request.getPeriod())) {
            // Group by day
            for (int i = 29; i >= 0; i--) {
                LocalDate date = LocalDate.now().minusDays(i);
                LocalDateTime dayStart = date.atStartOfDay();
                LocalDateTime dayEnd = date.atTime(23, 59, 59);
                
                BigDecimal dayRevenue = completedOrders.stream()
                        .filter(order -> {
                            LocalDateTime createdAt = order.getCreatedAt();
                            return createdAt != null && 
                                   createdAt.isAfter(dayStart) && 
                                   createdAt.isBefore(dayEnd);
                        })
                        .map(Order::getTotal)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);
                
                long dayOrders = filteredOrders.stream()
                        .filter(order -> {
                            LocalDateTime createdAt = order.getCreatedAt();
                            return createdAt != null && 
                                   createdAt.isAfter(dayStart) && 
                                   createdAt.isBefore(dayEnd);
                        })
                        .count();
                
                revenueByPeriod.put(date.toString(), dayRevenue);
                ordersByPeriod.put(date.toString(), dayOrders);
            }
        } else if ("month".equals(request.getPeriod())) {
            // Group by month (last 12 months)
            for (int i = 11; i >= 0; i--) {
                YearMonth month = YearMonth.now().minusMonths(i);
                LocalDateTime monthStart = month.atDay(1).atStartOfDay();
                LocalDateTime monthEnd = month.atEndOfMonth().atTime(23, 59, 59);
                
                BigDecimal monthRevenue = completedOrders.stream()
                        .filter(order -> {
                            LocalDateTime createdAt = order.getCreatedAt();
                            return createdAt != null && 
                                   createdAt.isAfter(monthStart) && 
                                   createdAt.isBefore(monthEnd);
                        })
                        .map(Order::getTotal)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);
                
                long monthOrders = filteredOrders.stream()
                        .filter(order -> {
                            LocalDateTime createdAt = order.getCreatedAt();
                            return createdAt != null && 
                                   createdAt.isAfter(monthStart) && 
                                   createdAt.isBefore(monthEnd);
                        })
                        .count();
                
                String monthKey = month.getMonth().toString().substring(0, 3) + " " + month.getYear();
                revenueByPeriod.put(monthKey, monthRevenue);
                ordersByPeriod.put(monthKey, monthOrders);
            }
        } else if ("year".equals(request.getPeriod())) {
            // Group by year (last 5 years)
            int currentYear = LocalDate.now().getYear();
            for (int i = 4; i >= 0; i--) {
                int year = currentYear - i;
                LocalDateTime yearStart = LocalDate.of(year, 1, 1).atStartOfDay();
                LocalDateTime yearEnd = LocalDate.of(year, 12, 31).atTime(23, 59, 59);
                
                BigDecimal yearRevenue = completedOrders.stream()
                        .filter(order -> {
                            LocalDateTime createdAt = order.getCreatedAt();
                            return createdAt != null && 
                                   createdAt.isAfter(yearStart) && 
                                   createdAt.isBefore(yearEnd);
                        })
                        .map(Order::getTotal)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);
                
                long yearOrders = filteredOrders.stream()
                        .filter(order -> {
                            LocalDateTime createdAt = order.getCreatedAt();
                            return createdAt != null && 
                                   createdAt.isAfter(yearStart) && 
                                   createdAt.isBefore(yearEnd);
                        })
                        .count();
                
                revenueByPeriod.put(String.valueOf(year), yearRevenue);
                ordersByPeriod.put(String.valueOf(year), yearOrders);
            }
        }
        
        stats.setRevenueByPeriod(revenueByPeriod);
        stats.setOrdersByPeriod(ordersByPeriod);
        
        // Top products
        Map<Long, TopProductDto> productStats = new HashMap<>();
        completedOrders.stream()
                .flatMap(order -> order.getItems() != null ? order.getItems().stream() : java.util.stream.Stream.empty())
                .forEach(item -> {
                    if (item.getProduct() != null) {
                        Long productId = item.getProduct().getId();
                        TopProductDto dto = productStats.getOrDefault(productId, new TopProductDto());
                        dto.setId(productId);
                        dto.setName(item.getProduct().getName());
                        dto.setSoldCount(dto.getSoldCount() != null ? dto.getSoldCount() + item.getQuantity() : item.getQuantity());
                        BigDecimal itemRevenue = item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
                        dto.setRevenue(dto.getRevenue() != null ? dto.getRevenue().add(itemRevenue) : itemRevenue);
                        if (item.getProduct().getImages() != null && !item.getProduct().getImages().isEmpty()) {
                            dto.setImageUrl(item.getProduct().getImages().get(0).getUrl());
                        }
                        productStats.put(productId, dto);
                    }
                });
        
        List<TopProductDto> topProducts = productStats.values().stream()
                .sorted(Comparator.comparing(TopProductDto::getSoldCount).reversed())
                .limit(10)
                .collect(Collectors.toList());
        stats.setTopProducts(topProducts);
        
        // Top brands
        Map<Long, TopBrandDto> brandStats = new HashMap<>();
        completedOrders.stream()
                .flatMap(order -> order.getItems() != null ? order.getItems().stream() : java.util.stream.Stream.empty())
                .forEach(item -> {
                    if (item.getProduct() != null && item.getProduct().getBrand() != null) {
                        Long brandId = item.getProduct().getBrand().getId();
                        TopBrandDto dto = brandStats.getOrDefault(brandId, new TopBrandDto());
                        dto.setId(brandId);
                        dto.setName(item.getProduct().getBrand().getName());
                        dto.setOrderCount(dto.getOrderCount() != null ? dto.getOrderCount() + 1 : 1L);
                        BigDecimal itemRevenue = item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
                        dto.setRevenue(dto.getRevenue() != null ? dto.getRevenue().add(itemRevenue) : itemRevenue);
                        brandStats.put(brandId, dto);
                    }
                });
        
        List<TopBrandDto> topBrands = brandStats.values().stream()
                .sorted(Comparator.comparing(TopBrandDto::getRevenue).reversed())
                .limit(10)
                .collect(Collectors.toList());
        stats.setTopBrands(topBrands);
        
        // Top categories
        Map<Long, TopCategoryDto> categoryStats = new HashMap<>();
        completedOrders.stream()
                .flatMap(order -> order.getItems() != null ? order.getItems().stream() : java.util.stream.Stream.empty())
                .forEach(item -> {
                    if (item.getProduct() != null && item.getProduct().getCategory() != null) {
                        Long categoryId = item.getProduct().getCategory().getId();
                        TopCategoryDto dto = categoryStats.getOrDefault(categoryId, new TopCategoryDto());
                        dto.setId(categoryId);
                        dto.setName(item.getProduct().getCategory().getName());
                        dto.setOrderCount(dto.getOrderCount() != null ? dto.getOrderCount() + 1 : 1L);
                        BigDecimal itemRevenue = item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
                        dto.setRevenue(dto.getRevenue() != null ? dto.getRevenue().add(itemRevenue) : itemRevenue);
                        categoryStats.put(categoryId, dto);
                    }
                });
        
        List<TopCategoryDto> topCategories = categoryStats.values().stream()
                .sorted(Comparator.comparing(TopCategoryDto::getRevenue).reversed())
                .limit(10)
                .collect(Collectors.toList());
        stats.setTopCategories(topCategories);
        
        return stats;
    }
}

