package com.vinicius.job_api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.vinicius.job_api.model.User;
import com.vinicius.job_api.service.UserService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/users")
@SecurityRequirement(name = "bearerAuth") // 🔐 protegido com JWT
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public List<User> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public User findById(@PathVariable Long id) {
        return service.findById(id);
    }
}