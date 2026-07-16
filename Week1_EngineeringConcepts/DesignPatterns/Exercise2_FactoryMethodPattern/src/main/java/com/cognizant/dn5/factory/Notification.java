package com.cognizant.dn5.factory;

public interface Notification {
    void notifyUser(String message);
    String getChannel();
}
