package com.cognizant.dn5.factory;

public class NotificationFactoryProvider {
    public static NotificationFactory getFactory(String channel) {
        return switch (channel.toUpperCase()) {
            case "EMAIL" -> new EmailNotificationFactory();
            case "SMS"   -> new SMSNotificationFactory();
            case "PUSH"  -> new PushNotificationFactory();
            default -> throw new IllegalArgumentException("Unknown channel: " + channel);
        };
    }
}
