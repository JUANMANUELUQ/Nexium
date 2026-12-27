package com.nexium.nexium.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nexium.nexium.dto.AccountDTO;
import com.nexium.nexium.dto.MessageDTO;
import com.nexium.nexium.exceptions.DuplicateResourceException;
import com.nexium.nexium.services.AccountService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/account")
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<MessageDTO<String>> createAccount(@Valid @RequestBody AccountDTO accountDTO) throws DuplicateResourceException {
        String accountId = accountService.createAccount(accountDTO);
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(new MessageDTO<>(false, accountId));
    }
    

}
