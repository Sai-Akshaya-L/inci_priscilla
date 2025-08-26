package com.example.admin.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.admin.model.AdminModel;
import com.example.admin.repository.AdminRepository;

/**
 * Service layer for Admin operations.
 * Acts as a bridge between controller and repository.
 */
@Service
public class AdminService {
    
    @Autowired
    private AdminRepository adminRepo;

    public List<AdminModel> findByTodaysOutage(LocalDateTime start, LocalDateTime end) {
        return adminRepo.findByStartTimeBetween(start, end);
    }
    
    public List<AdminModel> findByYesterdayPending(String status, LocalDateTime start, LocalDateTime end) {
        return adminRepo.findYesterdayPending(status, start, end);
    }
}

