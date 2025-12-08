package com.example.Vittles_notifications_api.repository;

import com.example.Vittles_notifications_api.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    // for user app
    @Query("SELECT n FROM Notification n " +
            "WHERE n.userId = :userId " +
            "AND (:lastId IS NULL OR n.id > :lastId) " +
            "ORDER BY n.id ASC")
    List<Notification> findForUser(Long userId, Long lastId);

    // for vendor app
    @Query("SELECT n FROM Notification n " +
            "WHERE n.vendorId = :vendorId " +
            "AND (:lastId IS NULL OR n.id > :lastId) " +
            "ORDER BY n.id ASC")
    List<Notification> findForVendor(Long vendorId, Long lastId);
}
