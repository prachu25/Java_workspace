package com.spring.security.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequestDTO {

    @NotBlank(message = "email is required!")
    private String email;

    @NotBlank(message = "Password is required!")
    private String password;

}
