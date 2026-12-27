package com.rohan.zomato.service;

import com.rohan.zomato.dto.request.LoginRequest;
import com.rohan.zomato.dto.request.RegisterRequest;
import com.rohan.zomato.dto.response.AuthResponse;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

}