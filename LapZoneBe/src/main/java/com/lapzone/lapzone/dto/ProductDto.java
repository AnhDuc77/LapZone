package com.lapzone.lapzone.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private BigDecimal originalPrice;
    private Integer discount;
    private String brand;
    private Integer stockQuantity;
    private Integer soldCount;
    private Double rating;
    private Integer reviewCount;
    private Long categoryId;
    private String categoryName;
    private List<String> images;
    private List<ProductSpecDto> specifications;
    private List<ProductVariantDto> variants;
    private Boolean isActive;
    private LocalDateTime createdAt;
}


