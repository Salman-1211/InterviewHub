package com.interviewhub.notification.service.impl;

import com.interviewhub.auth.entity.User;
import com.interviewhub.auth.repository.UserRepository;
import com.interviewhub.auth.security.SecurityUtils;
import com.interviewhub.notification.dto.request.CreateNotificationRequest;
import com.interviewhub.notification.dto.response.NotificationResponse;
import com.interviewhub.notification.entity.Notification;
import com.interviewhub.notification.mapper.NotificationMapper;
import com.interviewhub.notification.repository.NotificationRepository;
import com.interviewhub.notification.service.NotificationService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class NotificationServiceImpl
        implements NotificationService {

    private final NotificationRepository repository;
    private final UserRepository userRepository;
    private final NotificationMapper mapper;

    @Override
    public NotificationResponse create(
            CreateNotificationRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new EntityNotFoundException("User not found"));

        Notification notification = Notification.builder()
                .user(user)
                .title(request.getTitle())
                .message(request.getMessage())
                .notificationType(request.getNotificationType())
                .referenceId(request.getReferenceId())
                .reminderTime(request.getReminderTime())
                .build();

        repository.save(notification);

        return mapper.toResponse(notification);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getMyNotifications() {

        User currentUser = SecurityUtils.getCurrentUser();

        return repository
                .findByUser_IdOrderByCreatedAtDesc(currentUser.getId())
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getUnreadNotifications() {

        User currentUser = SecurityUtils.getCurrentUser();

        return repository
                .findByUser_IdAndIsReadFalseOrderByCreatedAtDesc(
                        currentUser.getId())
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public NotificationResponse markAsRead(UUID notificationId) {

        Notification notification =
                findOwnedNotification(notificationId);

        notification.setIsRead(true);

        return mapper.toResponse(notification);
    }

    @Override
    public void delete(UUID notificationId) {

        Notification notification =
                findOwnedNotification(notificationId);

        repository.delete(notification);
    }

    @Override
    @Transactional(readOnly = true)
    public long getUnreadCount() {

        User currentUser = SecurityUtils.getCurrentUser();

        return repository.countByUser_IdAndIsReadFalse(
                currentUser.getId());
    }

    @Override
    public void markAsSent(UUID notificationId) {

        Notification notification =
                repository.findById(notificationId)
                        .orElseThrow(() ->
                                new EntityNotFoundException(
                                        "Notification not found"));

        notification.setIsSent(true);
    }

    private Notification findOwnedNotification(
            UUID notificationId) {

        User currentUser = SecurityUtils.getCurrentUser();

        Notification notification =
                repository.findById(notificationId)
                        .orElseThrow(() ->
                                new EntityNotFoundException(
                                        "Notification not found"));

        if (!notification.getUser()
                .getId()
                .equals(currentUser.getId())) {

            throw new IllegalStateException(
                    "You can access only your own notifications.");
        }

        return notification;
    }

}
