package com.lapzone.lapzone.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StatisticsRequest {
    private String period; // "day", "month", "year"
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer year;
    private Integer month;
    private Integer day;
}

