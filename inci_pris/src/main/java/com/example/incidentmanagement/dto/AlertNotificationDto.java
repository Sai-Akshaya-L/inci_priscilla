package com.example.incidentmanagement.dto;

import java.time.LocalDateTime;

// This DTO contains only the fields the alert service needs to count outages.
public class AlertNotificationDto {
    private String incidentId;
    private String region;
    private String area;
    private LocalDateTime incidentTime;

    public AlertNotificationDto() {}

    public AlertNotificationDto(String incidentId, String region, String area, LocalDateTime incidentTime) {
        this.incidentId = incidentId;
        this.region = region;
        this.area = area;
        this.incidentTime = incidentTime;
    }

    // Getters and Setters
    public String getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(String incidentId) {
        this.incidentId = incidentId;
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

    public LocalDateTime getIncidentTime() {
        return incidentTime;
    }

    public void setIncidentTime(LocalDateTime incidentTime) {
        this.incidentTime = incidentTime;
    }

    @Override
    public String toString() {
        return "AlertNotificationDto{" +
               "incidentId='" + incidentId + '\'' +
               ", region='" + region + '\'' +
               ", area='" + area + '\'' +
               ", incidentTime=" + incidentTime +
               '}';
    }
}
