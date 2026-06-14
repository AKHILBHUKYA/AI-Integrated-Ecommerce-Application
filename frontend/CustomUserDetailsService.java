package com.novacart.security;

import com.novacart.entity.User;
import com.novacart.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;

import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CustomUserDetailsService
implements UserDetailsService {

    @Autowired
    private UserRepository repository;

    @Override
    public UserDetails loadUserByUsername(
            String email
    ) throws UsernameNotFoundException {

        User user =
                repository.findByEmail(email);

        if(user == null) {

            throw new UsernameNotFoundException(
                    "User Not Found"
            );
        }

        return new org.springframework.security.core.userdetails.User(

                user.getEmail(),
                user.getPassword(),
                new ArrayList<>()
        );
    }
}