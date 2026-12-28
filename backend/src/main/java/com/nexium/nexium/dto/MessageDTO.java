package com.nexium.nexium.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
    name = "Message",
    description = "Standard response structure used by the API"
)
public record MessageDTO<T>(
        @Schema(
                description = "Indicates whether the operation resulted in an error",
                example = "false",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        boolean error,
        @Schema(
                description = "Response payload containing the operation result or error details",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        T reply
) {
}