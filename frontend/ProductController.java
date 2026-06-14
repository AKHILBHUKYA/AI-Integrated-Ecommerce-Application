package com.novacart.controller;

import com.novacart.entity.Product;
import com.novacart.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin("*")
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping
    public List<Product> getProducts() {

        return service.getAllProducts();
    }

    @PostMapping
    public Product addProduct(
            @RequestBody Product product
    ) {

        return service.saveProduct(product);
    }
}