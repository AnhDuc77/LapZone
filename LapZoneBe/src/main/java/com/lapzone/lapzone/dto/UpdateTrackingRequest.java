package com.lapzone.lapzone.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdateTrackingRequest {
    @NotNull(message = "Status is required")
    @NotBlank(message = "Status is required")
    private String status;

    private String description;
    private String location;
    private String trackingNumber;
    private String carrier;
    private LocalDateTime estimatedDelivery;
}

