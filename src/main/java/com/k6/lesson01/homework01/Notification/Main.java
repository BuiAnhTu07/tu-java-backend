package com.k6.lesson01.homework01.Notification;

import com.k6.lesson01.homework01.Notification.service.INotificationService;
import com.k6.lesson01.homework01.Notification.service.impl.EmailNotificationImpl;
import com.k6.lesson01.homework01.Notification.service.impl.PushNotificationImpl;
import com.k6.lesson01.homework01.Notification.service.impl.SmsNotificationImpl;
import com.k6.lesson01.homework01.Notification.service.impl.ZaloNotificationImpl;

public class Main {
    public static  void main (String[] args) {
        INotificationService email = new EmailNotificationImpl();
        email.send("Welcome to AI5!");
        INotificationService Sms = new SmsNotificationImpl();
        Sms.send("Your OTP is 123456");
        INotificationService push = new PushNotificationImpl();
        push.send("New course available!");
        INotificationService zalo = new ZaloNotificationImpl();
        zalo.send("Xin chào tôi là Anh Tú");
    }
}
