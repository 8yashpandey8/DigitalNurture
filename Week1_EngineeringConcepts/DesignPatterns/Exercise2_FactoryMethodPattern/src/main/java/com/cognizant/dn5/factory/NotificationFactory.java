package com.cognizant.dn5.factory;

public abstract class NotificationFactory {
    // Factory Method
    public abstract Notification createNotification();

    // Template method that uses factory method
    public void sendNotification(String message) {
        Notification notification = createNotification();
        notification.notifyUser(message);
    }
}
