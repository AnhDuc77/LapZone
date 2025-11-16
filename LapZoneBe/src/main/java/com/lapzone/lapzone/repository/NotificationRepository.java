package com.lapzone.lapzone.repository;

import com.lapzone.lapzone.entity.Notification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    Page<Notification> findByUserIdOrderByCreatedAtDesc(Long userId, Pageable pageable);
    List<Notification> findByUserIdAndIsReadFalseOrderByCreatedAtDesc(Long userId);
    
    @Query("SELECT DISTINCT n FROM Notification n WHERE (n.isGlobal = true OR n.user.id = :userId) ORDER BY n.createdAt DESC")
    Page<Notification> findUserNotifications(@Param("userId") Long userId, Pageable pageable);
    
    long countByUserIdAndIsReadFalse(Long userId);
    long countByUserId(Long userId);
    
    // For admin: Get all notifications (both global and user-specific)
    List<Notification> findAll();
}

