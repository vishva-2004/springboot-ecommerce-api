package com.jtspringproject.JtSpringProject.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String username;
    private String password;
    private String email;
    private String address;
    private String role; // "ADMIN" or "USER"
}
