package com.lapzone.lapzone.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class CreateOrderRequest {
    @NotBlank(message = "Shipping name is required")
    private String shippingName;

    @NotBlank(message = "Shipping phone is required")
    private String shippingPhone;

    private Long shippingAddressId; // ID của Address entity (optional)

    private String paymentMethod;
    private String notes;
    
    @NotNull(message = "Cart items are required")
    private List<Long> cartItemIds;
}


