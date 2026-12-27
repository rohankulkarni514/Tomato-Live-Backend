package com.rohan.zomato.controller;

import com.rohan.zomato.dto.request.LoginRequest;
import com.rohan.zomato.dto.request.RegisterRequest;
import com.rohan.zomato.dto.response.AuthResponse;
import com.rohan.zomato.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
    @GetMapping("/test")
    public String test() {
        return "JWT Authentication Successful";
    }
}
