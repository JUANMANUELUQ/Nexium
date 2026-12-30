package com.nexium.nexium.dto;

import jakarta.validation.constraints.NotBlank;

public record CodeValidationDTO(
    @NotBlank(message="Validation code is required")
    String code
) {
}
