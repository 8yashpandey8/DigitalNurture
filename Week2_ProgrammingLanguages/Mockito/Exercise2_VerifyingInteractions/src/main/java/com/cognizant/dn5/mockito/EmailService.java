package com.cognizant.dn5.mockito;

public interface EmailService {
    void sendWelcomeEmail(String email);
    void sendPasswordReset(String email, String token);
    void sendNotification(String email, String subject, String body);
}
