package com.example.Factory.Method.implementations;

import com.example.Factory.Method.interfaces.Notification;

public class NotificationSMS implements Notification{
    @Override
    public String send(){
        return "Notificación vía SMS enviada exitosamente";
    }
}
