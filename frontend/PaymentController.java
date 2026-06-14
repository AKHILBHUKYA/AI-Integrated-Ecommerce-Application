package com.novacart.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin("*")
public class PaymentController {

    @PostMapping("/pay")
    public String processPayment() {

        return "Payment Successful";
    }
}