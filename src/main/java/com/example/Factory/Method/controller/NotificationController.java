package com.example.Factory.Method.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.Factory.Method.service.NotificationService;

@RestController
@RequestMapping("/notificaciones")
public class NotificationController {
   
    private final NotificationService service;

    public NotificationController(NotificationService service){
        this.service = service;
    }

    @GetMapping("/{type}")
    public String sendNotification(@PathVariable String type){
        return service.processSending(type);
    }
}
