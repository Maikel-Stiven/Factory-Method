package com.example.Factory.Method.service;

import org.springframework.stereotype.Service;
import com.example.Factory.Method.interfaces.Notification;
import com.example.Factory.Method.factory.NotificationFactory;

@Service
public class NotificationService {
    public String processSending (String type){
        Notification notification = NotificationFactory.createNotification(type);
        return notification.send();
    }
}
