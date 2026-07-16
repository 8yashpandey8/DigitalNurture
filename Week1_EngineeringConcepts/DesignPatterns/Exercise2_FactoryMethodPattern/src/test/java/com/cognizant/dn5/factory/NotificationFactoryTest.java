package com.cognizant.dn5.factory;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

class NotificationFactoryTest {

    @Test
    void emailFactory_createsEmailNotification() {
        NotificationFactory factory = new EmailNotificationFactory();
        Notification n = factory.createNotification();
        assertInstanceOf(EmailNotification.class, n);
        assertEquals("EMAIL", n.getChannel());
    }

    @Test
    void smsFactory_createsSMSNotification() {
        NotificationFactory factory = new SMSNotificationFactory();
        Notification n = factory.createNotification();
        assertInstanceOf(SMSNotification.class, n);
        assertEquals("SMS", n.getChannel());
    }

    @Test
    void pushFactory_createsPushNotification() {
        NotificationFactory factory = new PushNotificationFactory();
        Notification n = factory.createNotification();
        assertInstanceOf(PushNotification.class, n);
        assertEquals("PUSH", n.getChannel());
    }

    @ParameterizedTest
    @ValueSource(strings = {"EMAIL", "SMS", "PUSH"})
    void provider_returnsCorrectFactory(String channel) {
        NotificationFactory factory = NotificationFactoryProvider.getFactory(channel);
        assertNotNull(factory);
        Notification n = factory.createNotification();
        assertEquals(channel, n.getChannel());
    }

    @Test
    void provider_throwsForUnknownChannel() {
        assertThrows(IllegalArgumentException.class,
            () -> NotificationFactoryProvider.getFactory("TELEGRAM"));
    }
}
