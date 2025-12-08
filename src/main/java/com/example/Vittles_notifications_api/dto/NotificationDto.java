package com.example.Vittles_notifications_api.dto;

import com.example.Vittles_notifications_api.model.NotificationType;

import java.time.Instant;

public class NotificationDto {
    public Long id;
    public Long orderId;
    public String message;
    public NotificationType type;
    public Instant createdAt;

    public boolean read;

    public NotificationDto(Long id, Long orderId, String message,
            NotificationType type, Instant createdAt, boolean read) {
        this.id = id;
        this.orderId = orderId;
        this.message = message;
        this.type = type;
        this.createdAt = createdAt;
        this.read = read;
    }
}
