package com.vinicius.job_api.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthDTO {

    private String email;
    private String password;
}