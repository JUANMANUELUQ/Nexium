package com.nexium.nexium.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record AccountDTO(
    @Email(message="Email must be valid")
    String email,

    @NotBlank(message="Password is required")
    String password,
    
    @NotBlank(message="Username is required")
    String username
) {

}
