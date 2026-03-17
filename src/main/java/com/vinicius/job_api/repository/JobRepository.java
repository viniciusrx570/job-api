package com.vinicius.job_api.repository;

import com.vinicius.job_api.model.Job;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
        List<Job> findByTitleContainingIgnoreCase(String title);


}


