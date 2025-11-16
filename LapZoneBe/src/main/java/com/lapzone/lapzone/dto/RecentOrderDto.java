package com.lapzone.lapzone.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecentOrderDto {
    private Long id;
    private String orderNumber;
    private BigDecimal total;
    private String status;
    private LocalDateTime createdAt;
    private String customerName;
}

