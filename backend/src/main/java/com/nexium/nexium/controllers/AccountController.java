package com.nexium.nexium.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nexium.nexium.dto.AccountDTO;
import com.nexium.nexium.dto.CodeValidationDTO;
import com.nexium.nexium.dto.MessageDTO;
import com.nexium.nexium.dto.ValidationErrorResponse;
import com.nexium.nexium.exceptions.DuplicateResourceException;
import com.nexium.nexium.exceptions.InvalidValidationCodeException;
import com.nexium.nexium.exceptions.ResourceNotFoundException;
import com.nexium.nexium.services.AccountService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Tag(
    name = "Accounts",
    description = "Operations related to user account management."
)
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/accounts")
public class AccountController {

    private final AccountService accountService;

    @Operation(
        summary = "Create an account",
        description = "Creates a new user account in INACTIVE status.",
        operationId = "createAccount"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Account successfully created",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = MessageDTO.class),
                examples = {
                    @ExampleObject(
                        name = "Valid registration request",
                        summary = "Example of a valid registration request",
                        value = """
                            {
                                "error": false,
                                "reply": "user@email.com"
                            }
                            """
                    )
                }
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid account data provided",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ValidationErrorResponse.class),
                examples = {
                    @ExampleObject(
                        name = "Invalid user email",
                        summary = "Example of a invalid email request",
                        value = """
                            {
                                "error": true,
                                "reply": [
                                    {
                                    "field": "email",
                                    "message": "Email must be valid"
                                    }
                                ]
                            }
                            """
                    )
                }
            )
        ),
        @ApiResponse(
            responseCode = "409",
            description = "Account already exists in the database",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = MessageDTO.class),
                examples = {
                    @ExampleObject(
                        name = "Duplicate account request",
                        summary = "Example of a duplicate account request",
                        value = """
                            {
                            "error": true,
                            "reply": "Account with email user@email.com already exists."
                            }
                            """
                    )
                }
            )
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Internal data server error",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = MessageDTO.class),
                examples = {
                    @ExampleObject(
                        name = "Internal server error",
                        summary = "Example of an internal server error",
                        value = """
                            {
                            "error": true,
                            "reply": "An unexpected error occurred."
                            }
                            """
                    )
                }
            )
        )
    })
    @PostMapping
    public ResponseEntity<MessageDTO<String>> createAccount(@Valid @RequestBody AccountDTO accountDTO) throws DuplicateResourceException {
        String accountId = accountService.createAccount(accountDTO);
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(new MessageDTO<>(false, accountId));
    }

    @PostMapping("/{accountEmail}/activation")
    public ResponseEntity<MessageDTO<String>> activateAccount(@PathVariable String accountEmail,@Valid @RequestBody CodeValidationDTO codeValidation) throws ResourceNotFoundException, InvalidValidationCodeException {
        String accountId = accountService.activateAccount(accountEmail,codeValidation.code());
        return ResponseEntity.ok(new MessageDTO<>(false, accountId));
    }
    

}
