package com.example.Factory.Method.factory;

import com.example.Factory.Method.implementations.NotificationEmail;
import com.example.Factory.Method.implementations.NotificationSMS;
import com.example.Factory.Method.implementations.NotificationWhatsapp;
import com.example.Factory.Method.interfaces.INotification;

public class NotificationFactory {
    
    public static INotification createNotification (String type){
        if (type == null) {
            throw new IllegalArgumentException("El tipo de notificación no puede ser vacio");
        }

        return switch (type.toUpperCase()){
            case "EMAIL" -> new NotificationEmail();
            case "SMS" -> new NotificationSMS();
            case "WHATSAPP" -> new NotificationWhatsapp();
            default -> throw new IllegalArgumentException("");
        };
    }
}
