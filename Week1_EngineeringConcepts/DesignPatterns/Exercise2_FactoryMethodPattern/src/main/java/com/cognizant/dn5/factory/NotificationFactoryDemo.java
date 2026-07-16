package com.cognizant.dn5.factory;

public class NotificationFactoryDemo {
    public static void main(String[] args) {
        System.out.println("=== Factory Method Pattern Demo ===");

        NotificationFactory emailFactory = new EmailNotificationFactory();
        NotificationFactory smsFactory = new SMSNotificationFactory();
        NotificationFactory pushFactory = new PushNotificationFactory();

        emailFactory.sendNotification("Your order has been placed!");
        smsFactory.sendNotification("OTP: 482910");
        pushFactory.sendNotification("New message received.");

        // Static factory helper
        Notification n = NotificationFactoryProvider.getFactory("SMS").createNotification();
        System.out.println("Channel via provider: " + n.getChannel());
    }
}
