package com.interviewhub.notification.mapper;

import com.interviewhub.notification.dto.response.NotificationResponse;
import com.interviewhub.notification.entity.Notification;
import org.springframework.stereotype.Component;

@Component
public class NotificationMapper {

    public NotificationResponse toResponse(
            Notification notification) {

        return NotificationResponse.builder()
                .id(notification.getId())
                .userId(notification.getUser().getId())
                .title(notification.getTitle())
                .message(notification.getMessage())
                .notificationType(notification.getNotificationType())
                .referenceId(notification.getReferenceId())
                .reminderTime(notification.getReminderTime())
                .isRead(notification.getIsRead())
                .isSent(notification.getIsSent())
                .createdAt(notification.getCreatedAt())
                .build();
    }
}
