package com.example.admin.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.admin.model.AdminModel;

public interface AdminRepository extends JpaRepository<AdminModel, String> {

    List<AdminModel> findByStartTimeBetween(LocalDateTime start, LocalDateTime end);

    @Query("SELECT a FROM AdminModel a " +
           "WHERE a.status = :status " +
           "AND a.startTime BETWEEN :start AND :end")
    List<AdminModel> findYesterdayPending(@Param("status") String status,
                                               @Param("start") LocalDateTime start,
                                               @Param("end") LocalDateTime end);
}
