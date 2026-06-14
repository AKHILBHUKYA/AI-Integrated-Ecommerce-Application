package com.novacart.service;

import com.novacart.entity.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AIRecommendationService {

    public List<Product> recommendProducts(
            List<Product> products,
            String category
    ) {

        return products.stream()

                .filter(product ->
                        product.getCategory()
                                .equalsIgnoreCase(category))

                .collect(Collectors.toList());
    }
}