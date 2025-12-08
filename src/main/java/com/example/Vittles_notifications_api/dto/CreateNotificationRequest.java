package com.example.Vittles_notifications_api.dto;

import com.example.Vittles_notifications_api.model.NotificationType;

public class CreateNotificationRequest {

    private Long userId;    // optional
    private Long vendorId;  // optional
    private Long orderId;
    private NotificationType type;
    private String message;

    // === getters & setters ===
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getVendorId() {
        return vendorId;
    }

    public void setVendorId(Long vendorId) {
        this.vendorId = vendorId;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public NotificationType getType() {
        return type;
    }

    public void setType(NotificationType type) {
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
