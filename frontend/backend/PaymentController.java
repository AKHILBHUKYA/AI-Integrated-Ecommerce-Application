package com.novacart.controller;

import com.novacart.service.PaymentService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin("*")
public class PaymentController {

    @Autowired
    private PaymentService service;

    @PostMapping("/{amount}")
    public String createPayment(
            @PathVariable int amount
    ) throws Exception {

        return service.createOrder(amount);
    }
}