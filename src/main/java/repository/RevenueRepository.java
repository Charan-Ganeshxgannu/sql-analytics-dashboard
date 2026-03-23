package com.example.sqlanalytics.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class RevenueRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Map<String, Object>> getDailyRevenue() {
        String sql = "SELECT order_date, SUM(amount) AS daily_revenue, " +
                "SUM(SUM(amount)) OVER (ORDER BY order_date) AS running_total " +
                "FROM orders GROUP BY order_date ORDER BY order_date";
        return jdbcTemplate.queryForList(sql);
    }

    public List<Map<String, Object>> getMonthlyRevenue() {
        String sql = "SELECT DATE_FORMAT(order_date, '%Y-%m') AS month, " +
                "SUM(amount) AS monthly_revenue, " +
                "SUM(SUM(amount)) OVER (ORDER BY DATE_FORMAT(order_date, '%Y-%m')) AS running_total " +
                "FROM orders GROUP BY DATE_FORMAT(order_date, '%Y-%m') ORDER BY month";
        return jdbcTemplate.queryForList(sql);
    }
}