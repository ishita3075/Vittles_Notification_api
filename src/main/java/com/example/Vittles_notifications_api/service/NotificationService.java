package com.example.Vittles_notifications_api.service;

import com.example.Vittles_notifications_api.dto.NotificationDto;
import com.example.Vittles_notifications_api.model.Notification;
import com.example.Vittles_notifications_api.model.NotificationType;
import com.example.Vittles_notifications_api.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    // ===== create notifications =====

    public void createUserNotification(Long userId,
            Long orderId,
            NotificationType type,
            String message) {
        Notification n = new Notification();
        n.setUserId(userId);
        n.setOrderId(orderId);
        n.setType(type);
        n.setMessage(message);
        notificationRepository.save(n);
    }

    public void createVendorNotification(Long vendorId,
            Long orderId,
            NotificationType type,
            String message) {
        Notification n = new Notification();
        n.setVendorId(vendorId);
        n.setOrderId(orderId);
        n.setType(type);
        n.setMessage(message);
        notificationRepository.save(n);
    }

    // ===== fetch notifications =====

    public List<NotificationDto> getUserNotifications(Long userId, Long lastSeenId) {
        return notificationRepository.findForUser(userId, lastSeenId)
                .stream()
                .map(n -> new NotificationDto(
                        n.getId(),
                        n.getOrderId(),
                        n.getMessage(),
                        n.getType(),
                        n.getCreatedAt(),
                        n.isReadFlag() // ✅ Pass read status
                ))
                .toList();
    }

    public List<NotificationDto> getVendorNotifications(Long vendorId, Long lastSeenId) {
        return notificationRepository.findForVendor(vendorId, lastSeenId)
                .stream()
                .map(n -> new NotificationDto(
                        n.getId(),
                        n.getOrderId(),
                        n.getMessage(),
                        n.getType(),
                        n.getCreatedAt(),
                        n.isReadFlag() // ✅ Pass read status
                ))
                .toList();
    }

    // ===== update / delete =====

    public void markAsRead(Long notificationId) {
        notificationRepository.findById(notificationId).ifPresent(n -> {
            n.setReadFlag(true);
            notificationRepository.save(n);
        });
    }

    public void deleteNotification(Long notificationId) {
        notificationRepository.deleteById(notificationId);
    }

    public void clearAllUserNotifications(Long userId) {
        // We'll fetch all by user and delete them.
        // Or if you have a custom delete query in Repo, use that.
        // For simplicity, let's just find and delete.
        // Note: findForUser might strictly filter by lastSeenId if not careful,
        // so finding all by userId is safer if you add a method for it.
        // Assuming findForUser(userId, null) returns all:
        List<Notification> userNotifs = notificationRepository.findForUser(userId, null);
        notificationRepository.deleteAll(userNotifs);
    }
}
