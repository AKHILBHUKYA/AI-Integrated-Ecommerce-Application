package com.novacart.service;

import com.novacart.entity.Product;

import com.novacart.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public List<Product> getAllProducts() {

        return repository.findAll();
    }

    public Product saveProduct(
            Product product
    ) {

        return repository.save(product);
    }
}