package com.novacart.controller;

import com.novacart.entity.Product;

import com.novacart.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;

import org.springframework.data.domain.PageRequest;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pagination")
@CrossOrigin("*")
public class PaginationController {

    @Autowired
    private ProductRepository repository;

    @GetMapping("/{page}")
    public Page<Product> getProducts(

            @PathVariable int page

    ) {

        return repository.findAll(
                PageRequest.of(page,5)
        );
    }
}