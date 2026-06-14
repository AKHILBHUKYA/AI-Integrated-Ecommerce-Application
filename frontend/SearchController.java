package com.novacart.controller;

import com.novacart.entity.Product;
import com.novacart.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/search")
@CrossOrigin("*")
public class SearchController {

    @Autowired
    private ProductRepository repository;

    @GetMapping("/{keyword}")
    public List<Product> searchProducts(
            @PathVariable String keyword
    ) {

        List<Product> products =
                repository.findAll();

        return products.stream()

                .filter(product ->

                        product.getName()

                                .toLowerCase()

                                .contains(
                                        keyword.toLowerCase()
                                )
                )

                .collect(Collectors.toList());
    }
}