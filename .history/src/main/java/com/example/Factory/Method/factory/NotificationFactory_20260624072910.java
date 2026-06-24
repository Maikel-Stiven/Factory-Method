package com.example.Factory.Method.factory;

import javax.management.Notification;

public class NotificationFactory {
    
    public static Notification createNotification (String type){
        if (type == null) {
            throw new IllegalArgumentException("El tipo de notificación no puede ser vacio");
        }
    }
}
