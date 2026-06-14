package com.novacart.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
@CrossOrigin("*")
public class EmailController {

    @PostMapping
    public String sendEmail() {

        return "Email Sent Successfully";
    }
}