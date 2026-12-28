package com.nexium.nexium.unit.controllers;

import static org.hamcrest.Matchers.hasSize;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.nexium.nexium.config.SecurityConfig;
import com.nexium.nexium.controllers.AccountController;
import com.nexium.nexium.dto.AccountDTO;
import com.nexium.nexium.exceptions.DuplicateResourceException;
import com.nexium.nexium.services.AccountService;

@WebMvcTest(AccountController.class)
@Import(SecurityConfig.class)
class AccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AccountService accountService;

    @Test
    @DisplayName("Should return 400 when account data is invalid to create an account")
    void shouldReturnBadRequestWhenAccountDataIsInvalidCreateAccount() throws Exception {

        String invalidAccount = """
            {
                "email": "invalid-email",
                "password": "",
                "username": ""
            }
            """;

        mockMvc.perform(post("/v1/account")
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidAccount))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value(true))
            .andExpect(jsonPath("$.reply").isArray())
            .andExpect(jsonPath("$.reply", hasSize(3)))

            // Email validation
            .andExpect(jsonPath("$.reply[?(@.field == 'email')].message")
                .value("Email must be valid"))
            // Password validation
            .andExpect(jsonPath("$.reply[?(@.field == 'password')].message")
                .value("Password is required"))
            // Username validation
            .andExpect(jsonPath("$.reply[?(@.field == 'username')].message")
                .value("Username is required"));
    }

    @Test
    @DisplayName("Should return 409 when account with the same email already exists to create an account")
    void shouldReturnConflictWhenAccountWithSameEmailExistsCreateAccount() throws Exception {
        AccountDTO accountDTO = new AccountDTO("test@gmail.com", "password", "username");
        String accountData = """
            {
                "email": "%s",
                "password": "%s",
                "username": "%s"
            }
            """.formatted(accountDTO.email(),accountDTO.password(),accountDTO.username());
        when(accountService.createAccount(accountDTO))
            .thenThrow(new DuplicateResourceException("Account with email test@gmail.com already exists."));

        mockMvc.perform(post("/v1/account")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(accountData))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.error").value(true))
                .andExpect(jsonPath("$.reply").value("Account with email " + accountDTO.email() + " already exists."));
    }

    @Test
    @DisplayName("Should return 500 when doesn't have the required data to create an account")
    void shouldReturnInternalServerErrorWhenRequiredDataIsMissingCreateAccount() throws Exception {
        AccountDTO accountDTO = new AccountDTO("test@gmail.com", "password", "username");
        String accountData = """
            {
                "email": "%s",
                "password": "%s",
                "username": "%s"
            }
            """.formatted(accountDTO.email(),accountDTO.password(),accountDTO.username());
        when(accountService.createAccount(accountDTO))
            .thenThrow(new IllegalStateException("Account status INACTIVE not found in the database"));

        mockMvc.perform(post("/v1/account")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(accountData))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.error").value(true))
                .andExpect(jsonPath("$.reply").value("Account status INACTIVE not found in the database"));
    }

    
    @Test
    @DisplayName("Should return 201 when an account is created successfully")
    void shouldReturnCreatedWhenAccountIsCreatedSuccessfully() throws Exception {
        AccountDTO accountDTO = new AccountDTO("test@gmail.com", "password", "username");
        String accountData = """
            {
                "email": "%s",
                "password": "%s",
                "username": "%s"
            }
            """.formatted(accountDTO.email(),accountDTO.password(),accountDTO.username());
        when(accountService.createAccount(accountDTO))
            .thenReturn(accountDTO.email());

        mockMvc.perform(post("/v1/account")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(accountData))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.error").value(false))
                .andExpect(jsonPath("$.reply").value(accountDTO.email()));
    }

}