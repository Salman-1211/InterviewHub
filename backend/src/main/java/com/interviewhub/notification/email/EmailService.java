package com.interviewhub.notification.email;

public interface EmailService {

    void sendEmail(
            String to,
            String subject,
            String body);
}
