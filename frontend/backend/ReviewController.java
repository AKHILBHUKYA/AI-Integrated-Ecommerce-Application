package com.novacart.controller;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/review")
@CrossOrigin("*")
public class ReviewController {

    private Map<Long,List<String>> reviews =
            new HashMap<>();

    @PostMapping("/{productId}")
    public String addReview(

            @PathVariable Long productId,

            @RequestBody String review
    ) {

        reviews.putIfAbsent(
                productId,
                new ArrayList<>()
        );

        reviews.get(productId).add(review);

        return "Review Added";
    }

    @GetMapping("/{productId}")
    public List<String> getReviews(

            @PathVariable Long productId
    ) {

        return reviews.getOrDefault(
                productId,
                new ArrayList<>()
        );
    }
}