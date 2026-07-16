package com.cognizant.dn5.mockito;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceVerifyTest {

    @Mock
    private EmailService emailService;

    private NotificationService notificationService;

    @BeforeEach
    void setUp() {
        notificationService = new NotificationService(emailService);
    }

    @Test
    void welcomeNewUser_callsSendWelcomeEmailExactlyOnce() {
        notificationService.welcomeNewUser("user@example.com");

        // verify exact invocation count
        verify(emailService, times(1)).sendWelcomeEmail("user@example.com");
    }

    @Test
    void broadcastToAll_callsSendNotificationForEachEmail() {
        List<String> emails = List.of("a@test.com", "b@test.com", "c@test.com");

        notificationService.broadcastToAll(emails, "Sale!", "50% off today");

        // verify called 3 times total
        verify(emailService, times(3)).sendNotification(anyString(), eq("Sale!"), eq("50% off today"));
    }

    @Test
    void initiatePasswordReset_passesEmailAndAnyToken() {
        notificationService.initiatePasswordReset("user@example.com");

        // verify called once with specific email and any non-null token
        verify(emailService, times(1)).sendPasswordReset(eq("user@example.com"), anyString());
    }

    @Test
    void verifyNoMoreInteractions_afterWelcome() {
        notificationService.welcomeNewUser("user@example.com");

        verify(emailService).sendWelcomeEmail(anyString());
        verifyNoMoreInteractions(emailService);
    }

    @Test
    void argumentCaptor_capturesTokenValue() {
        ArgumentCaptor<String> tokenCaptor = ArgumentCaptor.forClass(String.class);

        notificationService.initiatePasswordReset("user@example.com");

        verify(emailService).sendPasswordReset(eq("user@example.com"), tokenCaptor.capture());
        String capturedToken = tokenCaptor.getValue();
        assertNotNull(capturedToken);
        assertFalse(capturedToken.isBlank());
    }
}
