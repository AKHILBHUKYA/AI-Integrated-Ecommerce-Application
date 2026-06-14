package com.novacart.controller;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/analytics")
@CrossOrigin("*")
public class AnalyticsController {

    @GetMapping
    public Map<String,Object> analytics() {

        Map<String,Object> data =
                new HashMap<>();

        data.put("totalSales",125000);

        data.put("totalOrders",245);

        data.put("users",120);

        data.put("products",50);

        return data;
    }
}