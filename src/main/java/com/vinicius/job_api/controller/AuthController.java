package com.vinicius.job_api.controller;

import org.springframework.web.bind.annotation.*;

import com.vinicius.job_api.dto.AuthDTO;
import com.vinicius.job_api.dto.RegisterDTO;
import com.vinicius.job_api.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterDTO dto) {
        return service.register(dto);
    }

    @PostMapping("/login")
    public String login(@RequestBody AuthDTO dto) {
        return service.login(dto);
    }
}