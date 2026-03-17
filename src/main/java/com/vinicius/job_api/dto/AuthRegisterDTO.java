package com.vinicius.job_api.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthRegisterDTO {
    public String name;
    public String email;
    public String password;
}