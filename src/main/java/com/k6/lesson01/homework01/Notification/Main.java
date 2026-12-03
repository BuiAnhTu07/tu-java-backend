package com.k6.lesson01.homework01.Notification;

import com.k6.lesson01.homework01.Notification.service.INotificationService;
import com.k6.lesson01.homework01.Notification.service.impl.EmailNotificationimpl;
import com.k6.lesson01.homework01.Notification.service.impl.PushNotificationimpl;
import com.k6.lesson01.homework01.Notification.service.impl.SmsNotificationimpl;
import com.k6.lesson01.homework01.Notification.service.impl.ZaloNotificationimpl;

public class Main {
    public static  void main (String[] args) {
        INotificationService email = new EmailNotificationimpl();
        email.send("Welcome to AI5!");
        INotificationService Sms = new SmsNotificationimpl();
        Sms.send("Your OTP is 123456");
        INotificationService push = new PushNotificationimpl();
        push.send("New course available!");
        INotificationService zalo = new ZaloNotificationimpl();
        zalo.send("Xin chào tôi là Anh Tú");
    }
}
