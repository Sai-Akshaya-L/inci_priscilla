package com.example.incidentmanagement.service;

import com.example.incidentmanagement.dto.AlertNotificationDto;
import com.example.incidentmanagement.dto.IncidentCreationDto;
import com.example.incidentmanagement.model.EngineerMappingModel;
import com.example.incidentmanagement.model.IncidentModel;
import com.example.incidentmanagement.model.Incidentstatus;
import com.example.incidentmanagement.repository.IncidentRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;

import java.util.List;
import java.util.Optional;

@Service
public class IncidentService {

    private final IncidentRepository incRepo;
    private final EngineerMappingService engServ;
    private final RestTemplate restTemp;
    private final SimpMessagingTemplate msgTemp; 
    @Value("${admin.service.url}")
    private String adminServiceUrl;
    @Value("${engineer.service.url}")
    private String engineerServiceUrl;

    public IncidentService(IncidentRepository incRepo,
    		EngineerMappingService engServ,
                           RestTemplate restTemp,
                           SimpMessagingTemplate msgTemp) {
        this.incRepo = incRepo;
        this.engServ = engServ;
        this.restTemp = restTemp;
        this.msgTemp = msgTemp;
    }

    /**
     * Creates a new incident from a DTO, assigns an engineer, saves it to the DB,
     * and notifies other microservices.
     * @param incidentDto The DTO containing incident creation details.
     * @return The newly created and saved IncidentModel.
     */
    public IncidentModel createIncidentFromDto(IncidentCreationDto incidentDto) {
        IncidentModel incident = new IncidentModel();
        incident.setIncId(incidentDto.getIncId());
        incident.setRegion(incidentDto.getRegion());
        incident.setArea(incidentDto.getArea());
        incident.setStartTime(incidentDto.getStartTime());
        incident.setExpectedEndTime(incidentDto.getExpectedEndTime());
        incident.setSeverity(incidentDto.getSeverity());

        // Default status for a new incident
        incident.setStatus(Incidentstatus.pending);

        // --- Engineer Assignment Logic ---
        Optional<EngineerMappingModel> assignedEngineerOptional = engServ.findEligibleEngineer(
            incident.getRegion(), incident.getArea()
        );

        if (assignedEngineerOptional.isPresent()) {
            incident.setAssignedEngineer(assignedEngineerOptional.get());
            System.out.println("Engineer " + assignedEngineerOptional.get().getEngineerName() + " (" + assignedEngineerOptional.get().getEngId() + ") assigned to incident " + incident.getIncId());
        } else {
            System.out.println("No eligible engineer found for incident " + incident.getIncId() + ". Incident remains unassigned.");
            incident.setAssignedEngineer(null); // Explicitly set to null if no engineer is assigned
        }
        // --- End Engineer Assignment Logic ---

        IncidentModel savedIncident = incRepo.save(incident);
        System.out.println("Incident " + savedIncident.getIncId() + " saved to incident_management DB.");

        // --- Notify Other Services ---
        // Notify Admin Management Service about the new incident
        try {
            System.out.println("Notifying Admin Management Service about new incident...");
            restTemp.postForObject(adminServiceUrl + "/api/admin-incidents", savedIncident, Void.class);
            System.out.println("Notification sent to Admin Management Service.");
        } catch (HttpClientErrorException e) {
            System.err.println("❌ Client Error notifying Admin Management: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
            e.printStackTrace();
        } catch (HttpServerErrorException e) {
            System.err.println("❌ Server Error notifying Admin Management: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
            e.printStackTrace();
        } catch (ResourceAccessException e) {
            System.err.println("❌ Network Error: Could not connect to Admin Management Service at " + adminServiceUrl);
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("❌ An unexpected error occurred notifying Admin Management Service: " + e.getMessage());
            e.printStackTrace();
        }

        // Notify Engineer Management Service about the new assignment
        if (savedIncident.getAssignedEngineer() != null) {
            try {
                System.out.println("Notifying Engineer Management Service about new assignment...");
                restTemp.postForObject(engineerServiceUrl + "/api/engineer-incidents/assign", savedIncident, Void.class);
                System.out.println("Notification sent to Engineer Management Service.");
            } catch (HttpClientErrorException e) {
                System.err.println("❌ Client Error notifying Engineer Management: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
                e.printStackTrace();
            } catch (HttpServerErrorException e) {
                System.err.println("❌ Server Error notifying Engineer Management: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
                e.printStackTrace();
            } catch (ResourceAccessException e) {
                System.err.println("❌ Network Error: Could not connect to Engineer Management Service at " + engineerServiceUrl);
                e.printStackTrace();
            } catch (Exception e) {
                System.err.println("❌ An unexpected error occurred notifying Engineer Management Service: " + e.getMessage());
                e.printStackTrace();
            }
        }
        // --- End Notify Other Services ---

        return savedIncident;
    }

    /**
     * Retrieves all incidents, eagerly fetching their assigned engineer details.
     * @return A list of IncidentModel objects.
     */
    public List<IncidentModel> getAllIncidents() {
        return incRepo.findAllWithAssignedEngineer();
    }

    /**
     * Retrieves an incident by its ID, eagerly fetching its assigned engineer details.
     * @param incId The ID of the incident.
     * @return The IncidentModel if found, otherwise null.
     */
    public IncidentModel getIncidentById(String incId) {
        return incRepo.findByIdWithAssignedEngineer(incId).orElse(null);
    }

    /**
     * Updates an incident's status and actual end time. This method is typically
     * called by the Engineer Management service when an engineer updates an incident.
     * @param incId The ID of the incident to update.
     * @param updatedIncident An IncidentModel containing the new status and actual end time.
     * @return The updated IncidentModel, or null if not found.
     */
    public IncidentModel updateIncidentStatusAndDetails(String incId, IncidentModel updatedIncident) {
        return incRepo.findById(incId).map(incident -> {
            incident.setStatus(updatedIncident.getStatus());
            incident.setActualEndTime(updatedIncident.getActualEndTime());
            // Potentially update other fields if provided by engineer_management, e.g., a description field
            // incident.setEngineerDescription(updatedIncident.getEngineerDescription());

            IncidentModel savedIncident = incRepo.save(incident);
            System.out.println("Incident " + savedIncident.getIncId() + " status updated to " + savedIncident.getStatus());

            // Notify Admin Management Service about the status change
            try {
                System.out.println("Notifying Admin Management Service about status update for incident " + incId + " to " + savedIncident.getStatus());
                restTemp.put(adminServiceUrl + "/api/admin-incidents/status/" + incId, savedIncident);
                System.out.println("Notification sent to Admin Management Service.");
            } catch (HttpClientErrorException e) {
                System.err.println("❌ Client Error notifying Admin Management of status update: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
                e.printStackTrace();
            } catch (HttpServerErrorException e) {
                System.err.println("❌ Server Error notifying Admin Management of status update: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
                e.printStackTrace();
            } catch (ResourceAccessException e) {
                System.err.println("❌ Network Error: Could not connect to Admin Management Service for status update at " + adminServiceUrl);
                e.printStackTrace();
            } catch (Exception e) {
                System.err.println("❌ An unexpected error occurred notifying Admin Management Service of status update: " + e.getMessage());
                e.printStackTrace();
            }
            
         // --- NEW: Notify Alert Service about the new incident via WebSockets ---
            try {
                System.out.println("Notifying Alert Service about new incident via WebSockets...");
                AlertNotificationDto alertDto = new AlertNotificationDto(
                    savedIncident.getIncId(),
                    savedIncident.getRegion(),
                    savedIncident.getArea(),
                    savedIncident.getStartTime()
                );
                // Send to a specific topic, which alert_service will be listening on
                msgTemp.convertAndSend("/topic/incident-alerts", alertDto); // <--- NEW WebSocket call
                System.out.println("WebSocket notification sent to Alert Service on /topic/incident-alerts.");
            } catch (Exception e) {
                System.err.println("❌ An unexpected error occurred notifying Alert Service via WebSockets: " + e.getMessage());
                e.printStackTrace();
            }
            // --- End NEW: Notify Alert Service ---

            return savedIncident;
        }).orElse(null);
    }

    /**
     * Deletes an incident by its ID.
     * @param incId The ID of the incident to delete.
     */
    public void deleteIncident(String incId) {
    	incRepo.deleteById(incId);
        System.out.println("Incident with ID " + incId + " deleted.");
        // Consider notifying other services about the deletion
    }
}
