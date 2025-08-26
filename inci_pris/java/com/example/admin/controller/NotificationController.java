package com.example.admin.controller;


import org.springframework.web.bind.annotation.*;

import com.example.admin.service.NotificationService;

@RestController
@RequestMapping("/api/admin/notifications")
public class NotificationController {

    private final NotificationService notiServ;

    public NotificationController(NotificationService notiServ) {
        this.notiServ = notiServ;
    }

    // Send custom message notification
    @PostMapping("/send")
    public String sendNotification(@RequestParam String message) {
    	notiServ.sendNotification("/topic/notifications", message);
        return "Notification sent: " + message;
    }
}

