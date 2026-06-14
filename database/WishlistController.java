package com.novacart.controller;

import com.novacart.entity.Wishlist;
import com.novacart.repository.WishlistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wishlist")
@CrossOrigin("*")
public class WishlistController {

    @Autowired
    private WishlistRepository repository;

    @PostMapping
    public Wishlist addWishlist(
            @RequestBody Wishlist wishlist
    ) {

        return repository.save(wishlist);
    }
}