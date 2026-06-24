package com.example.Factory.Method.implementations;

import com.example.Factory.Method.interfaces.Notification;

public class NotificationWhatsapp implements Notification {
    @Override
    public String send(){
        return "Notificación vía Whatsapp enviada exitosamente";
    }
}
