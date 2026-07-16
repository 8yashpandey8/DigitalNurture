package com.cognizant.dn5.factory;

public class EmailNotification implements Notification {
    @Override
    public void notifyUser(String message) {
        System.out.println("[EMAIL] Sending: " + message);
    }

    @Override
    public String getChannel() {
        return "EMAIL";
    }
}
