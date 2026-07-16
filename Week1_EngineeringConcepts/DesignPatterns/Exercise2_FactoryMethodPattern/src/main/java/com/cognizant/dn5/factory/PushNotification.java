package com.cognizant.dn5.factory;

public class PushNotification implements Notification {
    @Override
    public void notifyUser(String message) {
        System.out.println("[PUSH] Sending: " + message);
    }

    @Override
    public String getChannel() {
        return "PUSH";
    }
}
