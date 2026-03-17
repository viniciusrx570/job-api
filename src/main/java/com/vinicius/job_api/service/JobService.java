package com.vinicius.job_api.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.vinicius.job_api.dto.JobDTO;
import com.vinicius.job_api.exception.ResourceNotFoundException;
import com.vinicius.job_api.model.Job;

import com.vinicius.job_api.repository.JobRepository;

@Service
public class JobService {

    private final JobRepository repository;

    public JobService(JobRepository repository) {
        this.repository = repository;
    }

    public Job create(JobDTO dto) {

        Job job = new Job();
        job.setTitle(dto.getTitle());
        job.setDescription(dto.getDescription());
        job.setCompany(dto.getCompany());
        job.setLocation(dto.getLocation());
        job.setSalary(dto.getSalary());

        return repository.save(job);
    }

    public List<JobDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public JobDTO findById(Long id) {
        Job job = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));

        return toDTO(job);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    private JobDTO toDTO(Job job) {
        JobDTO dto = new JobDTO();

        dto.setTitle(job.getTitle());
        dto.setDescription(job.getDescription());
        dto.setCompany(job.getCompany());
        dto.setLocation(job.getLocation());
        dto.setSalary(job.getSalary());

        return dto;
    }

    public List<JobDTO> searchByTitle(String title) {

    return repository.findByTitleContainingIgnoreCase(title)
            .stream()
            .map(this::toDTO)
            .toList();
}
}
