package com.example.incidentmanagement.service;

import com.example.incidentmanagement.model.EngineerMappingModel;
import com.example.incidentmanagement.repository.EngineerMappingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class EngineerMappingService {

    @Autowired
    private EngineerMappingRepository engRepo;

    // Save or update engineer
    public EngineerMappingModel createEngineer(EngineerMappingModel engineer) {
        return engRepo.save(engineer);
    }

    
    public Optional<EngineerMappingModel> findEligibleEngineer(String incidentRegion, String incidentArea) {
        List<EngineerMappingModel> eligibleEngineers = engRepo.findByRegionAndAreaContaining(
            incidentRegion, incidentArea
        );

        if (eligibleEngineers.isEmpty()) {
            return Optional.empty(); // No engineers found for the given region and area
        }

        eligibleEngineers.sort(Comparator.comparing(EngineerMappingModel::getEngineerName));
        EngineerMappingModel chosenEngineer = eligibleEngineers.get(0);
        return Optional.of(chosenEngineer);
    }
    
    // Get all engineers
    public List<EngineerMappingModel> getAllEngineers() {
        return engRepo.findAll();
    }

    // Get engineer by ID
    public Optional<EngineerMappingModel> getEngineerById(String engId) {
        return engRepo.findById(engId);
    }

    // Delete engineer by ID
    public void deleteEngineer(String engId) {
    	 engRepo.deleteById(engId);
    }

    public EngineerMappingModel updateEngineer(String engId, EngineerMappingModel updatedEngineer) {
        return engRepo.findById(engId).map(engineer -> {
            engineer.setEngineerName(updatedEngineer.getEngineerName());
            engineer.setRegion(updatedEngineer.getRegion());
            engineer.setAreas(updatedEngineer.getAreas());
            engineer.setEmail(updatedEngineer.getEmail());
            // Save the updated engineer
            return engRepo.save(engineer);
        }).orElse(null); // Return null if engineer with ID not found
    }
    // Get engineers by region
    public List<EngineerMappingModel> getEngineersByRegion(String region) {
        return engRepo.findByRegion(region);
    }

    // Get engineers by name
    public List<EngineerMappingModel> getEngineersByName(String name) {
        return engRepo.findByEngineerName(name);
    }
}

