package com.novacart.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin("*")
public class OrderController {

    @PostMapping("/checkout")
    public String checkout() {

        return "Order Placed Successfully";
    }
}