package com.interviewhub.notification.scheduler;

import com.interviewhub.notification.email.EmailService;
import com.interviewhub.notification.entity.Notification;
import com.interviewhub.notification.repository.NotificationRepository;
import com.interviewhub.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class NotificationScheduler {

    private final NotificationRepository repository;
    private final EmailService emailService;
    private final NotificationService notificationService;

    @Scheduled(cron = "0 */5 * * * *")
    public void sendPendingNotifications() {

        List<Notification> notifications =
                repository.findByIsSentFalseAndReminderTimeLessThanEqual(
                        LocalDateTime.now());

        for (Notification notification : notifications) {

            emailService.sendEmail(
                    notification.getUser().getEmail(),
                    notification.getTitle(),
                    notification.getMessage());

            notificationService.markAsSent(
                    notification.getId());
        }
    }
}
