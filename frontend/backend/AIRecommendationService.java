package com.novacart.service;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AIRecommendationService {

    public List<String> getRecommendations(
            String keyword
    ) {

        List<String> all = Arrays.asList(
                "Gaming Laptop",
                "iPhone 15",
                "Smart Watch",
                "Wireless Earbuds",
                "Bluetooth Speaker"
        );

        List<String> result =
                new ArrayList<>();

        for(String item : all) {

            if(item.toLowerCase()
                    .contains(keyword.toLowerCase())) {

                result.add(item);
            }
        }

        return result;
    }
}