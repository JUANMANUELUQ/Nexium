package com.nexium.nexium.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
    name = "Validation",
    description = "Response structure used for validation errors"
)
public record ValidationDTO(
        @Schema(
                description = "Indicates the field that failed validation",
                example = "email",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        String field,
        @Schema(
                description = "Indicates the error message for the failed validation",
                example = "Email must be valid",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        String message
) {
}