package com.example.admin.controller;

import org.springframework.web.bind.annotation.*;

import com.example.admin.model.AdminModel;
import com.example.admin.service.EngineerAssignmentService;
import com.example.admin.service.NotificationService;

@RestController
@RequestMapping("/api/admin/incidents")
public class EngineerAssignmentController {

    private final EngineerAssignmentService engAsgnServ;
    private final NotificationService notiServ;

    public EngineerAssignmentController(EngineerAssignmentService engAsgnServ,
                                        NotificationService notificationService) {
        this.engAsgnServ = engAsgnServ;
        this.notiServ = notificationService;
    }

    // Assign engineer to an incident
    @PostMapping("/{incidentId}/assign/{engineerId}")
    public AdminModel assignEngineer(@PathVariable String incId,
                                        @PathVariable String engId) {
        AdminModel updatedIncident = engAsgnServ.assignEngineer(incId, engId);

        // Notify via WebSocket
        notiServ.notifyEngineerAssignment(incId, engId);

        return updatedIncident;
    }
}