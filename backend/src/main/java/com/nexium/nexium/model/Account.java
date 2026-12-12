package com.nexium.nexium.model;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Account {

    private String email;
    private String username;
    private String password;
    private LocalDateTime registrationDate;
    private String registrationValidationCode;
    private ValidationCode registrationValidationDate;
    private ValidationCode passwordValidationCode;


    @Builder
    public Account(String username, String email, String password, LocalDateTime registrationDate,
                   String registrationValidationCode, ValidationCode registrationValidationDate,
                   ValidationCode passwordValidationCode) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.registrationDate = registrationDate;
        this.registrationValidationCode = registrationValidationCode;
        this.registrationValidationDate = registrationValidationDate;
        this.passwordValidationCode = passwordValidationCode;
    }

}