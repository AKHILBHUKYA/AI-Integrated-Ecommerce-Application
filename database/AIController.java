package com.novacart.controller;

import com.novacart.entity.Product;
import com.novacart.service.AIRecommendationService;
import com.novacart.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin("*")
public class AIController {

    @Autowired
    private ProductService productService;

    @Autowired
    private AIRecommendationService aiService;

    @GetMapping("/recommend/{category}")
    public List<Product> recommendProducts(
            @PathVariable String category
    ) {

        List<Product> products =
                productService.getAllProducts();

        return aiService.recommendProducts(
                products,
                category
        );
    }
}