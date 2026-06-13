package com.krishibandhu.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

import com.krishibandhu.dto.LoginRequest;
import com.krishibandhu.dto.LoginResponse;
import com.krishibandhu.dto.RegisterRequest;
import com.krishibandhu.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public Map<String, String> register(
            @RequestBody RegisterRequest request) {

        String message = authService.register(request);

        Map<String, String> response = new HashMap<>();
        response.put("message", message);

        return response;
    }

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        return authService.login(request);
    }
}