package com.novacart.controller;

import com.novacart.entity.Review;
import com.novacart.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin("*")
public class ReviewController {

    @Autowired
    private ReviewRepository repository;

    @PostMapping
    public Review addReview(
            @RequestBody Review review
    ) {

        return repository.save(review);
    }
}