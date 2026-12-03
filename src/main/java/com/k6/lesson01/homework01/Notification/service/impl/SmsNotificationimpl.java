package com.k6.lesson01.homework01.Notification.service.impl;

import com.k6.lesson01.homework01.Notification.service.INotificationService;

public class SmsNotificationimpl implements INotificationService {
    @Override
    public void send(String message) {
        System.out.println("Sms sen: xin chào Anh Tú" + message);
    }
}
