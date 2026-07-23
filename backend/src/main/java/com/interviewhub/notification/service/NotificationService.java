package com.interviewhub.notification.service;

import com.interviewhub.notification.dto.request.CreateNotificationRequest;
import com.interviewhub.notification.dto.response.NotificationResponse;

import java.util.List;
import java.util.UUID;

public interface NotificationService {

    NotificationResponse create(CreateNotificationRequest request);

    List<NotificationResponse> getMyNotifications();

    List<NotificationResponse> getUnreadNotifications();

    NotificationResponse markAsRead(UUID notificationId);

    void delete(UUID notificationId);

    long getUnreadCount();

    void markAsSent(UUID notificationId);
}
