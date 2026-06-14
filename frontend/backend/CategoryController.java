package com.novacart.controller;

import com.novacart.entity.Product;
import com.novacart.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/category")
@CrossOrigin("*")
public class CategoryController {

    @Autowired
    private ProductRepository repository;

    @GetMapping("/{category}")
    public List<Product> getByCategory(
            @PathVariable String category
    ) {

        List<Product> products =
                repository.findAll();

        return products.stream()

                .filter(product ->

                        product.getCategory()

                                .equalsIgnoreCase(category)
                )

                .collect(Collectors.toList());
    }
}