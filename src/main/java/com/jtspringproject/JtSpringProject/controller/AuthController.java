package com.jtspringproject.JtSpringProject.controller;

import com.jtspringproject.JtSpringProject.dto.AuthResponse;
import com.jtspringproject.JtSpringProject.dto.RegisterRequest;
import com.jtspringproject.JtSpringProject.entity.User;
import com.jtspringproject.JtSpringProject.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody RegisterRequest request) {
        String token = authService.login(request.getUsername(), request.getPassword());
        return new AuthResponse(token);
    }
}
