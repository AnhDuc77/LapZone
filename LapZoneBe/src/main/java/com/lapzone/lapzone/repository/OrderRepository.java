package com.lapzone.lapzone.repository;

import com.lapzone.lapzone.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    @EntityGraph(attributePaths = {"items", "items.product", "items.variant", "user", "shippingAddress"})
    List<Order> findByUserIdOrderByCreatedAtDesc(Long userId);
    
    @EntityGraph(attributePaths = {"items", "items.product", "items.variant", "user", "shippingAddress"})
    Page<Order> findByUserIdOrderByCreatedAtDesc(Long userId, Pageable pageable);
    
    @EntityGraph(attributePaths = {"items", "items.product", "items.variant", "user", "shippingAddress"})
    Optional<Order> findByOrderNumber(String orderNumber);
    
    long countByUserId(Long userId);
    
    @EntityGraph(attributePaths = {"items", "items.product", "items.variant", "user", "shippingAddress"})
    @Query("SELECT o FROM Order o ORDER BY o.createdAt DESC")
    Page<Order> findAllByOrderByCreatedAtDesc(Pageable pageable);
    
    @EntityGraph(attributePaths = {"items", "items.product", "items.variant", "user", "shippingAddress"})
    Page<Order> findByStatusOrderByCreatedAtDesc(Order.OrderStatus status, Pageable pageable);
    
    @EntityGraph(attributePaths = {"items", "items.product", "items.variant", "user", "shippingAddress"})
    Page<Order> findByOrderNumberContainingIgnoreCaseOrderByCreatedAtDesc(String orderNumber, Pageable pageable);
    
    @EntityGraph(attributePaths = {"items", "items.product", "items.variant", "user", "shippingAddress"})
    Optional<Order> findById(Long id);
}


