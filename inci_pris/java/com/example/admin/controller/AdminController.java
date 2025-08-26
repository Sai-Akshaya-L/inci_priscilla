package com.example.admin.controller;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.example.admin.model.AdminModel;
import com.example.admin.repository.AdminRepository;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final AdminRepository admRepo;

    public AdminController(AdminRepository admRepo) {
        this.admRepo = admRepo;
    }

    @GetMapping("/outages")
    public List<AdminModel> getAllOutages() {
        return admRepo.findAll();
    }

    @GetMapping("/outages/today")
    public List<AdminModel> getTodaysOutages() {
        LocalDateTime start = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0).withNano(0);
        LocalDateTime end = LocalDateTime.now();
        return admRepo.findByStartTimeBetween(start, end);
    }

    @GetMapping("/outages/yesterday/{status}")
    public List<AdminModel> getYesterdaysPending(@PathVariable String status) {
        LocalDateTime start = LocalDateTime.now().minusDays(1).withHour(0).withMinute(0).withSecond(0).withNano(0);
        LocalDateTime end = LocalDateTime.now().minusDays(1).withHour(23).withMinute(59).withSecond(59).withNano(999_999_999);
        return admRepo.findYesterdayPending(status, start, end);
    }

    @PostMapping("/outages")
    public AdminModel saveOutage(@RequestBody AdminModel outage) {
        return admRepo.save(outage);
    }
}
