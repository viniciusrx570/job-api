package com.vinicius.job_api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.vinicius.job_api.dto.JobDTO;
import com.vinicius.job_api.model.Job;

import com.vinicius.job_api.service.*;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/jobs")
@SecurityRequirement(name = "bearerAuth")
public class JobController {

    private final JobService service;

    public JobController(JobService service) {
        this.service = service;
    }

    @PostMapping
    public Job create(@Valid @RequestBody JobDTO jobDTO) {
        return service.create(jobDTO);
    }

    @GetMapping
    public List<JobDTO> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public JobDTO findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/search")
    public List<JobDTO> search(@RequestParam String title) {
        return service.searchByTitle(title);
    }
}
