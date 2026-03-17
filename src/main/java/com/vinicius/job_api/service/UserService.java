package com.vinicius.job_api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vinicius.job_api.model.User;
import com.vinicius.job_api.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<User> findAll() {
        return repository.findAll();
    }

    public User findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
    }
}