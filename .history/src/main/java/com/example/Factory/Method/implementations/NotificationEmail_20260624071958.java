package com.example.Factory.Method.implementations;

import com.example.Factory.Method.interfaces.Notification;

public class NotificationEmail implements Notification {
    @Override
    public String send(){
        return "Notificación enviada con exito";
    }
}
