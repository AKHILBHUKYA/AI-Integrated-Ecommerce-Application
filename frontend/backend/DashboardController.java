package com.novacart.controller;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin("*")
public class DashboardController {

    @GetMapping
    public Map<String,Object> dashboardData() {

        Map<String,Object> data =
                new HashMap<>();

        data.put("revenue",250000);

        data.put("orders",520);

        data.put("users",300);

        data.put("products",120);

        return data;
    }
}