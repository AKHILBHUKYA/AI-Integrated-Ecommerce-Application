package com.novacart.controller;

import com.novacart.entity.User;
import com.novacart.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private AuthService service;

    @PostMapping("/register")
    public User register(@RequestBody User user) {

        return service.register(user);
    }

    @PostMapping("/login")
    public User login(@RequestBody User user) {

        return service.login(
                user.getEmail(),
                user.getPassword()
        );
    }
}