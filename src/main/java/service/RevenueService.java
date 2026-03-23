package com.example.sqlanalytics.service;

import com.example.sqlanalytics.repository.RevenueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class RevenueService {

    @Autowired
    private RevenueRepository revenueRepository;

    public List<Map<String, Object>> getDailyRevenue() {
        return revenueRepository.getDailyRevenue();
    }

    public List<Map<String, Object>> getMonthlyRevenue() {
        return revenueRepository.getMonthlyRevenue();
    }
}