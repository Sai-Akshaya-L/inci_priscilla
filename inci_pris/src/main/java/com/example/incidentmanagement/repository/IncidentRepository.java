package com.example.incidentmanagement.repository;

import com.example.incidentmanagement.model.IncidentModel;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface IncidentRepository extends JpaRepository<IncidentModel, String> {
	// Custom query to fetch an IncidentModel by ID and eagerly load its assigned EngineerMapping
    // This avoids an N+1 problem if you immediately need engineer details after fetching an incident.
    @Query("SELECT i FROM IncidentModel i JOIN FETCH i.assignedEngineer WHERE i.incId = :incId")
    Optional<IncidentModel> findByIdWithAssignedEngineer(@Param("incId") String incId);

    // Custom query to fetch all IncidentModels and eagerly load their assigned EngineerMapping
    // Useful for displaying a list of incidents with their assigned engineer's names.
    @Query("SELECT i FROM IncidentModel i LEFT JOIN FETCH i.assignedEngineer")
    List<IncidentModel> findAllWithAssignedEngineer();
}
