package com.novacart.controller;

import com.novacart.entity.Product;
import com.novacart.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/products")
@CrossOrigin("*")
public class AdminProductController {

    @Autowired
    private ProductRepository repository;

    @GetMapping
    public List<Product> getProducts() {

        return repository.findAll();
    }

    @PostMapping
    public Product addProduct(
            @RequestBody Product product
    ) {

        return repository.save(product);
    }

    @PutMapping("/{id}")
    public Product updateProduct(

            @PathVariable Long id,

            @RequestBody Product updated
    ) {

        Product product =
                repository.findById(id).orElseThrow();

        product.setName(updated.getName());

        product.setPrice(updated.getPrice());

        product.setCategory(updated.getCategory());

        product.setDescription(
                updated.getDescription()
        );

        return repository.save(product);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(
            @PathVariable Long id
    ) {

        repository.deleteById(id);

        return "Product Deleted";
    }
}