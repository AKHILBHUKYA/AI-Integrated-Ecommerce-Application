package com.novacart.controller;

import com.novacart.dto.LoginRequest;

import com.novacart.entity.User;

import com.novacart.security.JwtUtil;

import com.novacart.service.AuthService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private AuthService service;

    @PostMapping("/register")
    public User register(
            @RequestBody User user
    ) {

        return service.register(user);
    }

    @PostMapping("/login")
    public Map<String,String> login(

            @RequestBody LoginRequest request
    ) {

        User user = service.login(

                request.getEmail(),

                request.getPassword()
        );

        Map<String,String> response =
                new HashMap<>();

        if(user != null) {

            String token =
                    JwtUtil.generateToken(
                            user.getEmail()
                    );

            response.put("token",token);

            response.put("message",
                    "Login Success");

            return response;
        }

        response.put(
                "message",
                "Invalid Credentials"
        );

        return response;
    }
}