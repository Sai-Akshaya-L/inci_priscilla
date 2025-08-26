package com.example.admin.service;

import com.example.admin.model.AdminModel;
import com.example.admin.repository.AdminRepository;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Service
public class IncidentSyncService {

    private final AdminRepository admRepo;
    private final RestTemplate restTemp;
    private final DiscoveryClient disClient;
    private final SimpMessagingTemplate msgTemp;

 
    public IncidentSyncService(AdminRepository admRepo,
                               RestTemplate restTemp,
                               DiscoveryClient disClient,
                               SimpMessagingTemplate msgTemp) {
        this.admRepo = admRepo;
        this.restTemp = restTemp;
        this.disClient = disClient;
        this.msgTemp = msgTemp;
    }

    /**
     * Scheduled method - fetch incidents from incident service every 5 minutes
     */
    @Scheduled(fixedRate = 300000) // 5 min
    public void syncIncidentsFromIncidentService() {
        try {
            String baseUrl = disClient
                    .getInstances("incident-management-service")
                    .get(0)
                    .getUri()
                    .toString();

            String apiUrl = baseUrl + "/api/incidents/today"; // change path to actual Incident Service endpoint
            AdminModel[] incidents = restTemp.getForObject(apiUrl, AdminModel[].class);

            if (incidents != null) {
                Arrays.stream(incidents).forEach(incident -> {
                	admRepo.save(incident); // upsert into DB
                });
            }

            System.out.println("✅ Incidents synced at " + LocalDateTime.now());

        } catch (Exception e) {
            System.err.println("❌ Error syncing incidents: " + e.getMessage());
        }
    }

    /**
     * Called when Incident Service pushes a new incident via WebSocket
     */
    public void handleNewIncident(AdminModel incident) {
        // Save to DB
    	admRepo.save(incident);

        // Forward to WebSocket clients subscribed to /topic/incidents
    	msgTemp.convertAndSend("/topic/incidents", incident);

        System.out.println("📡 Realtime incident received + broadcasted: " + incident.getIncId());
    }

    /**
     * For manual fetch (REST API call from controller)
     */
    public List<AdminModel> getTodaysIncidents() {
        LocalDateTime start = LocalDateTime.now().toLocalDate().atStartOfDay();
        LocalDateTime end = LocalDateTime.now();
        return admRepo.findByStartTimeBetween(start, end);
    }
}
