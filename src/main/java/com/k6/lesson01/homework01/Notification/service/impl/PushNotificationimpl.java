package com.k6.lesson01.homework01.Notification.service.impl;

import com.k6.lesson01.homework01.Notification.service.INotificationService;

public class PushNotificationimpl implements INotificationService {
    public void send(String message) {
        System.out.println("Push notification sent: " + message);
    }
}
