package com.nexium.nexium.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nexium.nexium.dto.AccountDTO;
import com.nexium.nexium.dto.MessageDTO;
import com.nexium.nexium.services.AccountService;
import com.nexium.nexium.exceptions.DuplicateResourceException;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/account")
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<MessageDTO<String>> createAccount(@Valid @RequestBody AccountDTO accountDTO) throws DuplicateResourceException {
        String accountId = accountService.createAccount(accountDTO);
        return ResponseEntity.ok(new MessageDTO<>(false, accountId));
    }
    

}
