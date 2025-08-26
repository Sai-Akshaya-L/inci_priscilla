package com.example.incidentmanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.incidentmanagement.model.EngineerMappingModel;

public interface EngineerMappingRepository extends JpaRepository<EngineerMappingModel, String> {

    // Custom query methods if needed
    List<EngineerMappingModel> findByRegion(String region);

    List<EngineerMappingModel> findByEngineerName(String engineerName);

    @Query("SELECT e FROM EngineerMappingModel e WHERE e.region = :region AND e.areas LIKE %:area%")
    List<EngineerMappingModel> findByRegionAndAreaContaining(@Param("region") String region, @Param("area") String area);
}

