package com.nexium.nexium.model.entity;

import java.time.LocalDateTime;

import com.nexium.nexium.model.embeddable.ValidationCode;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "Account")
public class Account {

    @Id
    @Column(name="email",nullable=false,length=254)
    private String email;
    @Column(name="username",nullable=false,length=20)
    private String username;
    @Column(name="password",nullable=false)
    private String password;
    @Column(name="registrationDate",nullable=false)
    private LocalDateTime registrationDate;
    @Embedded
    @AttributeOverrides({
        @AttributeOverride(
            name = "code",
            column = @Column(name = "registrationValidationCode")
        ),
        @AttributeOverride(
            name = "creationDate",
            column = @Column(name = "registrationValidationDate")
        )
    })
    private ValidationCode registrationValidationCode;
    @Embedded
    @AttributeOverrides({
        @AttributeOverride(
            name = "code",
            column = @Column(name = "passwordValidationCode")
        ),
        @AttributeOverride(
            name = "creationDate",
            column = @Column(name = "passwordValidationDate")
        )
    })
    private ValidationCode passwordValidationCode;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "role", nullable = false)
    private AccountRole role;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "status", nullable = false)
    private AccountStatus status;


    @Builder
    public Account(String username, String email, String password, LocalDateTime registrationDate,
                   ValidationCode registrationValidationCode, ValidationCode passwordValidationCode,
                   AccountRole role, AccountStatus status) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.registrationDate = registrationDate;
        this.registrationValidationCode = registrationValidationCode;
        this.passwordValidationCode = passwordValidationCode;
        this.role = role;
        this.status = status;
    }

}