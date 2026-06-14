package com.novacart.controller;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/wishlist")
@CrossOrigin("*")
public class WishlistController {

    private List<String> wishlist =
            new ArrayList<>();

    @PostMapping("/{item}")
    public String addToWishlist(
            @PathVariable String item
    ) {

        wishlist.add(item);

        return "Added to wishlist";
    }

    @GetMapping
    public List<String> getWishlist() {

        return wishlist;
    }
}