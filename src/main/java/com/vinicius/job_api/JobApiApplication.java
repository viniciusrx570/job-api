package com.vinicius.job_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;



@OpenAPIDefinition(
    info = @Info(
        title = "Job API",
        version = "1.0",
        description = "API de vagas e usuários"
    )
)
@SpringBootApplication
public class JobApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(JobApiApplication.class, args);
	}

}
