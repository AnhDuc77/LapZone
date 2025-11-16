package com.lapzone.lapzone.service;

import com.lapzone.lapzone.dto.CreateNotificationRequest;
import com.lapzone.lapzone.dto.NotificationDto;
import com.lapzone.lapzone.entity.Notification;
import com.lapzone.lapzone.entity.User;
import com.lapzone.lapzone.repository.NotificationRepository;
import com.lapzone.lapzone.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Comparator;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotificationService {
    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    @Transactional
    public NotificationDto createNotification(CreateNotificationRequest request) {
        Notification notification = new Notification();
        
        if (request.getUserId() != null) {
            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            notification.setUser(user);
        }

        notification.setType(Notification.NotificationType.valueOf(request.getType()));
        notification.setTitle(request.getTitle());
        notification.setMessage(request.getMessage());
        notification.setActionUrl(request.getActionUrl());
        notification.setIsGlobal(request.getIsGlobal() != null ? request.getIsGlobal() : false);

        Notification saved = notificationRepository.save(notification);
        return mapToDto(saved);
    }

    public Page<NotificationDto> getUserNotifications(Long userId, Pageable pageable) {
        return notificationRepository.findUserNotifications(userId, pageable).map(this::mapToDto);
    }

    // For admin: Get all unique notifications (grouped by title, message for global notifications)
    public Page<NotificationDto> getAllNotificationsForAdmin(Pageable pageable) {
        // Get all notifications
        List<Notification> allNotifications = notificationRepository.findAll();
        
        // Group global notifications by title and message to avoid duplicates
        // For user-specific notifications, keep them as is
        List<NotificationDto> uniqueNotifications = allNotifications.stream()
                .collect(Collectors.groupingBy(
                    n -> {
                        if (n.getIsGlobal() != null && n.getIsGlobal()) {
                            // Group global notifications by title and message only
                            // All global notifications with same title+message are the same notification
                            return "GLOBAL|" + n.getTitle() + "|" + n.getMessage();
                        } else {
                            // User-specific notifications are unique by ID
                            return "USER|" + n.getId().toString();
                        }
                    }
                ))
                .values()
                .stream()
                .map(group -> {
                    // For global notifications, take the first one (they're all the same)
                    // For user-specific, take the notification itself
                    Notification first = group.get(0);
                    NotificationDto dto = mapToDto(first);
                    // For global notifications, set userId to null to indicate it's for all users
                    if (first.getIsGlobal() != null && first.getIsGlobal()) {
                        dto.setUserId(null);
                    }
                    return dto;
                })
                .sorted(Comparator.comparing(NotificationDto::getCreatedAt, Comparator.nullsLast(Comparator.reverseOrder())))
                .collect(Collectors.toList());
        
        // Paginate manually
        int start = (int) pageable.getOffset();
        int end = Math.min(start + pageable.getPageSize(), uniqueNotifications.size());
        List<NotificationDto> pagedContent = start < uniqueNotifications.size() 
            ? uniqueNotifications.subList(start, end)
            : List.of();
        
        return new PageImpl<>(
            pagedContent,
            pageable,
            uniqueNotifications.size()
        );
    }

    public List<NotificationDto> getUnreadNotifications(Long userId) {
        return notificationRepository.findByUserIdAndIsReadFalseOrderByCreatedAtDesc(userId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public long getUnreadCount(Long userId) {
        return notificationRepository.countByUserIdAndIsReadFalse(userId);
    }

    @Transactional
    public NotificationDto markAsRead(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification not found"));
        notification.setIsRead(true);
        notification.setReadAt(java.time.LocalDateTime.now());
        Notification updated = notificationRepository.save(notification);
        return mapToDto(updated);
    }

    @Transactional
    public void markAllAsRead(Long userId) {
        List<Notification> notifications = notificationRepository.findByUserIdAndIsReadFalseOrderByCreatedAtDesc(userId);
        notifications.forEach(n -> {
            n.setIsRead(true);
            n.setReadAt(java.time.LocalDateTime.now());
        });
        notificationRepository.saveAll(notifications);
    }

    @Transactional
    public void createOrderNotification(Long userId, Long orderId, String orderNumber) {
        Notification notification = new Notification();
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        notification.setUser(user);
        notification.setType(Notification.NotificationType.ORDER);
        notification.setTitle("Đơn hàng mới");
        notification.setMessage("Đơn hàng #" + orderNumber + " của bạn đã được tạo thành công");
        notification.setActionUrl("/app/profile?tab=orders");
        notification.setIsGlobal(false);
        notificationRepository.save(notification);
    }

    @Transactional
    public void createGlobalNotification(CreateNotificationRequest request) {
        // Create notification for all users
        List<User> allUsers = userRepository.findAll();
        for (User user : allUsers) {
            Notification notification = new Notification();
            notification.setUser(user);
            notification.setType(Notification.NotificationType.valueOf(request.getType()));
            notification.setTitle(request.getTitle());
            notification.setMessage(request.getMessage());
            notification.setActionUrl(request.getActionUrl());
            notification.setIsGlobal(true);
            notificationRepository.save(notification);
        }
    }

    private NotificationDto mapToDto(Notification notification) {
        NotificationDto dto = new NotificationDto();
        dto.setId(notification.getId());
        if (notification.getUser() != null) {
            dto.setUserId(notification.getUser().getId());
        }
        dto.setType(notification.getType().name());
        dto.setTitle(notification.getTitle());
        dto.setMessage(notification.getMessage());
        dto.setIsRead(notification.getIsRead());
        dto.setReadAt(notification.getReadAt());
        dto.setActionUrl(notification.getActionUrl());
        dto.setIsGlobal(notification.getIsGlobal());
        dto.setCreatedAt(notification.getCreatedAt());
        return dto;
    }
}

