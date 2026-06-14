package com.novacart.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notify")
@CrossOrigin("*")
public class NotificationController {

    @PostMapping
    public String sendNotification() {

        return "Notification Sent";
    }
}