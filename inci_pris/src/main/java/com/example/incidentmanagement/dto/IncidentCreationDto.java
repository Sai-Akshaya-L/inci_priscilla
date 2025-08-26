package com.example.incidentmanagement.dto;

import java.time.LocalDateTime;

public class IncidentCreationDto {
    private String incId;
    private String region;
    private String area;
    private LocalDateTime startTime;
    private LocalDateTime expectedEndTime;
    private String severity;
    
    // Getters and Setters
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
}