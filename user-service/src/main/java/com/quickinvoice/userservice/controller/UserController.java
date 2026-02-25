package com.quickinvoice.userservice.controller;

import com.quickinvoice.userservice.entity.User;
import com.quickinvoice.userservice.repository.UserRepository;
import com.quickinvoice.userservice.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    public User register(@RequestBody User user){
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }

    @PostMapping("/login")
    public Map<String,String> login(@RequestBody User request){
        User user = repo.findByEmail(request.getEmail())
                .orElseThrow();

        if(!encoder.matches(request.getPassword(), user.getPassword()))
            throw new RuntimeException("Invalid credentials");

        String token = jwtUtil.generateToken(user.getEmail());
        return Map.of("token",token);
    }
}