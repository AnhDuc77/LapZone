package com.lapzone.lapzone.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "product_variants")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductVariant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(name = "variant_name")
    private String variantName; // Ví dụ: "Space Gray - 16GB - 512GB"

    @Column(name = "color")
    private String color; // Màu sắc

    @Column(name = "ram")
    private String ram; // RAM: 8GB, 16GB, 32GB, etc.

    @Column(name = "storage")
    private String storage; // Storage: 256GB, 512GB, 1TB, etc.

    @Column(name = "sku", unique = true)
    private String sku; // Stock Keeping Unit - mã sản phẩm

    @Column(name = "price", precision = 19, scale = 2)
    private BigDecimal price; // Giá riêng cho variant này (nếu khác với product base price)

    @Column(name = "stock_quantity", nullable = false)
    private Integer stockQuantity = 0;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "image_url")
    private String imageUrl; // Hình ảnh riêng cho variant này

    @OneToMany(mappedBy = "variant", fetch = FetchType.LAZY)
    private List<Cart> carts;

    @OneToMany(mappedBy = "variant", fetch = FetchType.LAZY)
    private List<OrderItem> orderItems;
}

