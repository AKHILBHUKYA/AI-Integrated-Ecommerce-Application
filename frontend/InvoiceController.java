package com.novacart.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/invoice")
@CrossOrigin("*")
public class InvoiceController {

    @GetMapping("/{id}")
    public String generateInvoice(
            @PathVariable Long id
    ) {

        return "Invoice Generated For Order : " + id;
    }
}