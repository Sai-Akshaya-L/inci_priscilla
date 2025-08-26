package com.example.incidentmanagement.model;


import java.util.Objects;

import jakarta.persistence.*;

@Entity
@Table(name="EngineerMapping")
public class EngineerMappingModel {
	
	@Id
	@Column(name = "eng_id")
	private String engId;
	@Column(name = "engineer_name")
	private String engineerName;
	@Column(name = "region")
	private String region;
	@Column(name = "areas")
	private String areas;
	@Column(name = "email")
	private String email;
	
	// Default constructor required by JPA
	public EngineerMappingModel() {}
	
	public EngineerMappingModel(String engId, String engineerName, String region, String areas, String email) {
		// TODO Auto-generated constructor stub
		this.engId=engId;
		this.engineerName=engineerName;
		this.region=region;
		this.areas=areas;
		this.email=email;
	}
	public String getEngId() {
		return engId;
	}
	public void setEngId(String engId) {
		this.engId = engId;
	}
	public String getEngineerName() {
		return engineerName;
	}
	public void setEngineerName(String engineerName) {
		this.engineerName = engineerName;
	}
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	public String getAreas() {
		return areas;
	}
	public void setAreas(String areas) {
		this.areas = areas;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	// You might also want to override equals(), hashCode(), and toString() for better debugging and collection handling
		@Override
		public String toString() {
			return "EngineerMappingModel{" +
				   "engId='" + engId + '\'' +
				   ", engineerName='" + engineerName + '\'' +
				   ", region='" + region + '\'' +
				   ", areas='" + areas + '\'' +
				   ", email='" + email + '\'' +
				   '}';
				   
		}
		@Override
		public boolean equals(Object o) {
			if (this == o) return true;
			if (o == null || getClass() != o.getClass()) return false;
			EngineerMappingModel that = (EngineerMappingModel) o;
			return Objects.equals(engId, that.engId);
		}

		@Override
		public int hashCode() {
			return Objects.hash(engId);
		}
	
}