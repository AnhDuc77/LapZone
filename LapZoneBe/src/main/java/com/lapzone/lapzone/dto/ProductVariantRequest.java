package com.lapzone.lapzone.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductVariantRequest {
    private String variantName;
    private String color;
    private String ram;
    private String storage;
    private String sku;
    private BigDecimal price;
    private Integer stockQuantity;
    private Boolean isActive = true;
    private String imageUrl;
}

