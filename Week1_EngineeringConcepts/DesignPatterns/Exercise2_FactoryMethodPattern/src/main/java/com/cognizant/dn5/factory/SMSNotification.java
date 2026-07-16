package com.cognizant.dn5.factory;

public class SMSNotification implements Notification {
    @Override
    public void notifyUser(String message) {
        System.out.println("[SMS] Sending: " + message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }
}
