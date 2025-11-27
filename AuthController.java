package com.example.advancedblog.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.advancedblog.dto.AuthRequest;
import com.example.advancedblog.dto.AuthResponse;
import com.example.advancedblog.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {
    @Autowired private AuthService authService;

    @PostMapping("/register")
    public AuthResponse register(@RequestBody AuthRequest req) {
        String token = authService.register(req.username, req.username+"@example.com", req.password);
        return new AuthResponse(token);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest req) {
        String token = authService.login(req.username, req.password);
        if(token==null) throw new RuntimeException("Invalid credentials");
        return new AuthResponse(token);
    }
}
