package com.novacart.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin("*")
public class ChatBotController {

    @PostMapping
    public String chat(
            @RequestBody String message
    ) {

        if(message.toLowerCase().contains("laptop")) {

            return "Recommended Product : Gaming Laptop";
        }

        if(message.toLowerCase().contains("mobile")) {

            return "Recommended Product : iPhone 15";
        }

        return "Please search another product";
    }
}