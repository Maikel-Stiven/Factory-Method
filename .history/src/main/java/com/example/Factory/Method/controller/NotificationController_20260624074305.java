package com.example.Factory.Method.controller;

import org.springframework.web.bind.annotation.RestController;
import com.example.Factory.Method.service.NotificationService;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.Factory.Method.service.NotificationService;

@RestController
@RequestMapping("/notificaciones")
public class NotificationController {
   
    private final NotificationService service;

    

}
