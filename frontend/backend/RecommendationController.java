package com.novacart.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/recommend")
@CrossOrigin("*")
public class RecommendationController {

    @GetMapping
    public List<String> recommendations() {

        List<String> products =
                new ArrayList<>();

        products.add("Gaming Laptop");

        products.add("Wireless Headphones");

        products.add("Smart Watch");

        return products;
    }
}