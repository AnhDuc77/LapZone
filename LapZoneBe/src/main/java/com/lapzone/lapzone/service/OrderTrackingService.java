package com.lapzone.lapzone.service;

import com.lapzone.lapzone.dto.OrderTrackingDto;
import com.lapzone.lapzone.dto.UpdateTrackingRequest;
import com.lapzone.lapzone.entity.Order;
import com.lapzone.lapzone.entity.OrderTracking;
import com.lapzone.lapzone.entity.User;
import com.lapzone.lapzone.repository.OrderRepository;
import com.lapzone.lapzone.repository.OrderTrackingRepository;
import com.lapzone.lapzone.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderTrackingService {
    private final OrderTrackingRepository trackingRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public List<OrderTrackingDto> getOrderTracking(Long orderId) {
        return trackingRepository.findByOrderIdOrderByCreatedAtAsc(orderId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public OrderTrackingDto addTracking(Long orderId, Long updatedById, UpdateTrackingRequest request) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        User updatedBy = userRepository.findById(updatedById)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Chỉ Employee hoặc Admin mới được cập nhật tracking
        if (updatedBy.getRole() != User.Role.EMPLOYEE && updatedBy.getRole() != User.Role.ADMIN) {
            throw new RuntimeException("Only employees or admins can update tracking");
        }

        OrderTracking tracking = new OrderTracking();
        tracking.setOrder(order);
        tracking.setStatus(OrderTracking.TrackingStatus.valueOf(request.getStatus()));
        tracking.setDescription(request.getDescription());
        tracking.setLocation(request.getLocation());
        tracking.setTrackingNumber(request.getTrackingNumber());
        tracking.setCarrier(request.getCarrier());
        tracking.setEstimatedDelivery(request.getEstimatedDelivery());
        tracking.setUpdatedBy(updatedBy);

        OrderTracking saved = trackingRepository.save(tracking);

        // Cập nhật trạng thái hiện tại của order
        order.setCurrentTrackingStatus(tracking.getStatus());
        orderRepository.save(order);

        return mapToDto(saved);
    }

    public OrderTrackingDto getLatestTracking(Long orderId) {
        OrderTracking tracking = trackingRepository.findFirstByOrderIdOrderByCreatedAtDesc(orderId);
        if (tracking == null) {
            return null;
        }
        return mapToDto(tracking);
    }

    private OrderTrackingDto mapToDto(OrderTracking tracking) {
        OrderTrackingDto dto = new OrderTrackingDto();
        dto.setId(tracking.getId());
        dto.setOrderId(tracking.getOrder().getId());
        dto.setStatus(tracking.getStatus().name());
        dto.setDescription(tracking.getDescription());
        dto.setLocation(tracking.getLocation());
        dto.setTrackingNumber(tracking.getTrackingNumber());
        dto.setCarrier(tracking.getCarrier());
        dto.setEstimatedDelivery(tracking.getEstimatedDelivery());
        dto.setCreatedAt(tracking.getCreatedAt());
        if (tracking.getUpdatedBy() != null) {
            dto.setUpdatedById(tracking.getUpdatedBy().getId());
            dto.setUpdatedByName(tracking.getUpdatedBy().getName());
        }
        return dto;
    }
}

