package com.example.incidentmanagement.controller;

import com.example.incidentmanagement.model.EngineerMappingModel;
import com.example.incidentmanagement.service.EngineerMappingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/engineers")
public class EngineerMappingController {

    private final EngineerMappingService engServ;

    public EngineerMappingController(EngineerMappingService engServ) {
        this.engServ = engServ;
    }

    /**
     * Handles POST requests to create a new engineer.
     * This can be used for initial population of engineers or by an admin interface.
     * @param engineer The EngineerMapping object to create.
     * @return A ResponseEntity with the created EngineerMapping and HTTP status.
     */
    @PostMapping
    public ResponseEntity<EngineerMappingModel> createEngineer(@RequestBody EngineerMappingModel engineer) {
        try {
            EngineerMappingModel createdEngineer = engServ.createEngineer(engineer);
            return new ResponseEntity<>(createdEngineer, HttpStatus.CREATED);
        } catch (Exception e) {
            System.err.println("Error creating engineer: " + e.getMessage());
            e.printStackTrace();
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Handles GET requests to retrieve all engineers.
     * @return A list of all EngineerMapping objects.
     */
    @GetMapping
    public List<EngineerMappingModel> getAllEngineers() {
        return engServ.getAllEngineers();
    }

    /**
     * Handles GET requests to retrieve a single engineer by their ID.
     * @param engId The ID of the engineer to retrieve.
     * @return A ResponseEntity with the EngineerMapping if found, or NOT_FOUND status.
     */
    @GetMapping("/{engId}")
    public ResponseEntity<EngineerMappingModel> getEngineerById(@PathVariable String engId) {
        Optional<EngineerMappingModel> engineer = engServ.getEngineerById(engId);
        return engineer.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                       .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    /**
     * Handles PUT requests to update an existing engineer's details.
     * @param engId The ID of the engineer to update.
     * @param engineer The EngineerMapping object with updated details.
     * @return A ResponseEntity with the updated EngineerMapping and HTTP status.
     */
    @PutMapping("/{engId}")
    public ResponseEntity<EngineerMappingModel> updateEngineer(@PathVariable String engId, @RequestBody EngineerMappingModel engineer) {
        EngineerMappingModel updatedEngineer = engServ.updateEngineer(engId, engineer);
        if (updatedEngineer != null) {
            return new ResponseEntity<>(updatedEngineer, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Handles DELETE requests to remove an engineer by their ID.
     * @param engId The ID of the engineer to delete.
     * @return A ResponseEntity with NO_CONTENT status.
     */
    @DeleteMapping("/{engId}")
    public ResponseEntity<Void> deleteEngineer(@PathVariable String engId) {
    	engServ.deleteEngineer(engId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
