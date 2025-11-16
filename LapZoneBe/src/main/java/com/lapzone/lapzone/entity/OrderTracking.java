package com.lapzone.lapzone.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "order_tracking")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderTracking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TrackingStatus status;

    @Column(columnDefinition = "TEXT")
    private String description; // Mô tả chi tiết

    @Column(name = "location")
    private String location; // Vị trí hiện tại (nếu đang vận chuyển)

    @Column(name = "tracking_number")
    private String trackingNumber; // Mã vận đơn

    @Column(name = "carrier")
    private String carrier; // Đơn vị vận chuyển

    @Column(name = "estimated_delivery")
    private LocalDateTime estimatedDelivery; // Ngày dự kiến giao hàng

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "updated_by")
    private User updatedBy; // Người cập nhật trạng thái

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public enum TrackingStatus {
        ORDER_PLACED, // Đã đặt hàng
        PAYMENT_CONFIRMED, // Xác nhận thanh toán
        PROCESSING, // Đang xử lý
        PACKED, // Đã đóng gói
        SHIPPED, // Đã gửi hàng
        IN_TRANSIT, // Đang vận chuyển
        OUT_FOR_DELIVERY, // Đang giao hàng
        DELIVERED, // Đã giao hàng
        CANCELLED, // Đã hủy
        RETURNED, // Đã trả hàng
        REFUNDED // Đã hoàn tiền
    }
}

