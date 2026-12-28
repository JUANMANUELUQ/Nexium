package com.nexium.nexium.dto;

import java.util.List;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "ValidationErrorResponse")
public record ValidationErrorResponse(
    boolean error,

    @ArraySchema(
        schema = @Schema(implementation = ValidationDTO.class)
    )
    List<ValidationDTO> reply
) {
}