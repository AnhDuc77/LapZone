package com.lapzone.lapzone.repository;

import com.lapzone.lapzone.entity.OrderTracking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderTrackingRepository extends JpaRepository<OrderTracking, Long> {
    List<OrderTracking> findByOrderIdOrderByCreatedAtAsc(Long orderId);
    OrderTracking findFirstByOrderIdOrderByCreatedAtDesc(Long orderId); // Trạng thái mới nhất
}

