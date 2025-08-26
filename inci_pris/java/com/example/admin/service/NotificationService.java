package com.example.admin.service;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final SimpMessagingTemplate msgTemp;

    public NotificationService(SimpMessagingTemplate messagingTemplate) {
        this.msgTemp = messagingTemplate;
    }

    // Generic notification sender
    public void sendNotification(String destination, Object payload) {
    	msgTemp.convertAndSend(destination, payload);
    }

    // Specific: notify when engineer is assigned
    public void notifyEngineerAssignment(String incId, String engId) {
        String message = "Engineer " + engId + " assigned to Incident " + incId;
        msgTemp.convertAndSend("/topic/assignments", message);
    }
}