package com.nexium.nexium.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Schema(
    name = "Account",
    description = "Response structure used for account information"
)
public record AccountDTO(
    @Schema(
        description = "Indicates email address of the account",
        example = "user@email.com",
        format = "email",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @Email(message="Email must be valid")
    String email,

    @Schema(
        description = "Indicates the password of the account",
        example = "password123",
        format = "password",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message="Password is required")
    String password,
    
    @Schema(
        description = "Indicates the username of the account",
        example = "user123",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message="Username is required")
    String username
) {

}
