package com.example.sqlanalytics.controller;

import com.example.sqlanalytics.service.RevenueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class RevenueController {

    @Autowired
    private RevenueService revenueService;

    @GetMapping("/api/revenue/daily")
    public List<Map<String, Object>> getDailyRevenue() {
        return revenueService.getDailyRevenue();
    }

    @GetMapping("/api/revenue/monthly")
    public List<Map<String, Object>> getMonthlyRevenue() {
        return revenueService.getMonthlyRevenue();
    }
}