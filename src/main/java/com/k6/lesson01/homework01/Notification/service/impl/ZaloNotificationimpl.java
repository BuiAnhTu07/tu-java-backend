package com.k6.lesson01.homework01.Notification.service.impl;

import com.k6.lesson01.homework01.Notification.service.INotificationService;

public class ZaloNotificationimpl implements INotificationService {
    public void send(String message) {
        System.out.println("Zalo send: " + message);
    }
}
