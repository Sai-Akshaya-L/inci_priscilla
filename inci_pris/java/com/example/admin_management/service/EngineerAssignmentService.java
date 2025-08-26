package com.example.admin_management.service;


import org.springframework.stereotype.Service;

import com.example.admin.model.AdminModel;
import com.example.admin.repository.AdminRepository;

import java.util.Optional;

@Service
public class EngineerAssignmentService {

    private final AdminRepository admRepo;

    public EngineerAssignmentService(AdminRepository admRepo) {
        this.admRepo = admRepo;
    }

    // Assign engineer to incident (just store engId)
    public AdminModel assignEngineer(String incId, String engId) {
        Optional<AdminModel> optionalIncident = admRepo.findById(incId);

        if (optionalIncident.isPresent()) {
        	AdminModel incident = optionalIncident.get();
            incident.setEngId(engId);   // ✅ only storing engId
            return admRepo.save(incident);
        } else {
            throw new RuntimeException("Incident not found with ID: " + incId);
        }
    }
}
