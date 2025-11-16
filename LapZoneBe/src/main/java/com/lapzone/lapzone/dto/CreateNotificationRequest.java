package com.lapzone.lapzone.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateNotificationRequest {
    private Long userId; // null nếu là global notification
    private String type; // ORDER, PROMOTION, SYSTEM, etc.
    
    @NotBlank(message = "Title is required")
    private String title;
    
    @NotBlank(message = "Message is required")
    private String message;
    
    private String actionUrl;
    private Boolean isGlobal = false;
}

