package com.example.Vittles_notifications_api.controller;

import com.example.Vittles_notifications_api.dto.CreateNotificationRequest;
import com.example.Vittles_notifications_api.dto.NotificationDto;
import com.example.Vittles_notifications_api.service.NotificationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    // quick test
    // GET http://localhost:8080/api/notifications/ping
    @GetMapping("/ping")
    public String ping() {
        return "OK";
    }

    // POST http://localhost:8080/api/notifications/create
    @PostMapping("/create")
    public void createNotification(@RequestBody CreateNotificationRequest request) {

        if (request.getUserId() != null) {
            notificationService.createUserNotification(
                    request.getUserId(),
                    request.getOrderId(),
                    request.getType(),
                    request.getMessage());
        }

        if (request.getVendorId() != null) {
            notificationService.createVendorNotification(
                    request.getVendorId(),
                    request.getOrderId(),
                    request.getType(),
                    request.getMessage());
        }
    }

    // GET http://localhost:8080/api/notifications/user/1
    @GetMapping("/user/{userId}")
    public List<NotificationDto> getUserNotifications(
            @PathVariable Long userId,
            @RequestParam(required = false) Long lastSeenId) {

        return notificationService.getUserNotifications(userId, lastSeenId);
    }

    // GET http://localhost:8080/api/notifications/vendor/5
    @GetMapping("/vendor/{vendorId}")
    public List<NotificationDto> getVendorNotifications(
            @PathVariable Long vendorId,
            @RequestParam(required = false) Long lastSeenId) {

        return notificationService.getVendorNotifications(vendorId, lastSeenId);
    }

    // PATCH http://localhost:8080/api/notifications/{id}/read
    @PatchMapping("/{id}/read")
    public void markAsRead(@PathVariable Long id) {
        notificationService.markAsRead(id);
    }

    // DELETE http://localhost:8080/api/notifications/{id}
    @DeleteMapping("/{id}")
    public void deleteNotification(@PathVariable Long id) {
        notificationService.deleteNotification(id);
    }

    // DELETE http://localhost:8080/api/notifications/user/{userId}/all
    @DeleteMapping("/user/{userId}/all")
    public void clearAllUserNotifications(@PathVariable Long userId) {
        notificationService.clearAllUserNotifications(userId);
    }
}
