package com.example.incidentmanagement.controller;


import com.example.incidentmanagement.dto.IncidentCreationDto; // import the new DTO
import com.example.incidentmanagement.model.IncidentModel;
import com.example.incidentmanagement.service.IncidentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incidents")
public class IncidentController {

    private final IncidentService incServ;

    public IncidentController(IncidentService incServ) {
        this.incServ = incServ;
    }

    // Create a new incident using the new DTO
    @PostMapping
    public ResponseEntity<IncidentModel> createIncident(@RequestBody IncidentCreationDto incidentDto) {
        System.out.println("Received POST request for incident creation with DTO: " + incidentDto.getIncId());
        try {
            IncidentModel createdIncident = incServ.createIncidentFromDto(incidentDto);
            return new ResponseEntity<>(createdIncident, HttpStatus.CREATED);
        } catch (Exception e) {
            System.err.println("Error creating incident from DTO: " + e.getMessage());
            e.printStackTrace();
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping
    public List<IncidentModel> getAllIncidents() {
        return incServ.getAllIncidents();
    }

    @GetMapping("/{incId}")
    public IncidentModel getIncidentById(@PathVariable String incId) {
        return incServ.getIncidentById(incId);
    }

    @PutMapping("/status/{incId}")
    public ResponseEntity<IncidentModel> updateIncidentStatus(
            @PathVariable String incId,
            @RequestBody IncidentModel incidentUpdates) {
        System.out.println("Received PUT request for incident status update for ID: " + incId);
        IncidentModel updatedIncident = incServ.updateIncidentStatusAndDetails(incId, incidentUpdates);
        if (updatedIncident != null) {
            return new ResponseEntity<>(updatedIncident, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{incId}")
    public void deleteIncident(@PathVariable String incId) {
    	incServ.deleteIncident(incId);
    }
}