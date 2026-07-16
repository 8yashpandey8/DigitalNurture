package com.cognizant.dn5.mockito;

public class NotificationService {
    private final EmailService emailService;

    public NotificationService(EmailService emailService) {
        this.emailService = emailService;
    }

    public void welcomeNewUser(String email) {
        emailService.sendWelcomeEmail(email);
    }

    public void initiatePasswordReset(String email) {
        String token = generateToken();
        emailService.sendPasswordReset(email, token);
    }

    public void broadcastToAll(java.util.List<String> emails, String subject, String body) {
        for (String email : emails) {
            emailService.sendNotification(email, subject, body);
        }
    }

    private String generateToken() {
        return java.util.UUID.randomUUID().toString();
    }
}
