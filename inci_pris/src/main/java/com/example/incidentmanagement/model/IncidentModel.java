package com.example.incidentmanagement.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="incidents")
public class IncidentModel {

    @Id
    private String incId;
    private String region;
    private String area;
    private LocalDateTime startTime;
    private LocalDateTime expectedEndTime;
    private String severity;
    
    @Enumerated(EnumType.STRING)
    private Incidentstatus status;
    private LocalDateTime actualEndTime;
   
 // Define a Many-to-One relationship with EngineerMapping
    @ManyToOne(fetch = FetchType.LAZY) // Fetch lazily to avoid loading engineer every time
    @JoinColumn(name = "assigned_engineer_id", referencedColumnName = "eng_id")  // Map to the column in IncidentModel and reference EngineerMapping's engId
    private EngineerMappingModel assignedEngineer;
    
	public String getIncId() {
		return incId;
	}
	public void setIncId(String incId) {
		this.incId = incId;
	}
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	public String getArea() {
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}
	public LocalDateTime getStartTime() {
		return startTime;
	}
	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}
	public LocalDateTime getExpectedEndTime() {
		return expectedEndTime;
	}
	public void setExpectedEndTime(LocalDateTime expectedEndTime) {
		this.expectedEndTime = expectedEndTime;
	}
	
	public String getSeverity() {
		return severity;
	}
	public void setSeverity(String severity) {
		this.severity = severity;
	}
	public LocalDateTime getActualEndTime() {
		return actualEndTime;
	}
	public void setActualEndTime(LocalDateTime actualEndTime) {
		this.actualEndTime = actualEndTime;
	}
	public Incidentstatus getStatus() {
		return status;
	}
	public void setStatus(Incidentstatus status) {
		this.status = status;
	}

	 public EngineerMappingModel getAssignedEngineer() {
	        return assignedEngineer;
	    }
	    public void setAssignedEngineer(EngineerMappingModel assignedEngineer) {
	        this.assignedEngineer = assignedEngineer;
	    }
    // Getters and Setters
   
}
