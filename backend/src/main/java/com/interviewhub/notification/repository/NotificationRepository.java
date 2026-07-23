package com.interviewhub.notification.repository;

import com.interviewhub.notification.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface NotificationRepository
        extends JpaRepository<Notification, UUID> {

    List<Notification> findByUser_IdOrderByCreatedAtDesc(
            UUID userId);

    List<Notification> findByUser_IdAndIsReadFalseOrderByCreatedAtDesc(
            UUID userId);

    List<Notification> findByIsSentFalseAndReminderTimeLessThanEqual(
            LocalDateTime currentTime);

    long countByUser_IdAndIsReadFalse(
            UUID userId);
}
