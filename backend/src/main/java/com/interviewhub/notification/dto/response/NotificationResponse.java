package com.interviewhub.notification.dto.response;

import com.interviewhub.notification.enums.NotificationType;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationResponse {

    private UUID id;

    private UUID userId;

    private String title;

    private String message;

    private NotificationType notificationType;

    private UUID referenceId;

    private LocalDateTime reminderTime;

    private Boolean isRead;

    private Boolean isSent;

    private LocalDateTime createdAt;
}
