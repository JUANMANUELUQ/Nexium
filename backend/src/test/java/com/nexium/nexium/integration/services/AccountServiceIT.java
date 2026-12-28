package com.nexium.nexium.integration.services;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.nexium.nexium.model.entity.Account;
import com.nexium.nexium.model.entity.AccountRole;
import com.nexium.nexium.model.entity.AccountStatus;
import com.nexium.nexium.model.enums.AccountRoleEnum;
import com.nexium.nexium.model.enums.AccountStatusEnum;
import com.nexium.nexium.repositories.AccountRepo;
import com.nexium.nexium.repositories.AccountRoleRepo;
import com.nexium.nexium.repositories.AccountStatusRepo;

import jakarta.transaction.Transactional;

@SpringBootTest
@Transactional
public class AccountServiceIT {

    @Autowired
    private AccountRoleRepo accountRoleRepo;
    @Autowired
    private AccountStatusRepo accountStatusRepo;
    @Autowired
    private AccountRepo AccountRepo;

    @Test
    @DisplayName("Should find indicated account roles")
    void shouldFindIndicatedAccountRoles() {
        Optional<AccountRole> roleAdmin = accountRoleRepo.findByName(AccountRoleEnum.ADMIN);
        Optional<AccountRole> roleUser = accountRoleRepo.findByName(AccountRoleEnum.USER);

        assertAll(
            () -> assertTrue(roleAdmin.isPresent(), "Admin role should be present"),
            () -> assertTrue(roleUser.isPresent(), "User role should be present")
        );
    }

    @Test
    @DisplayName("Should find indicated account status")
    void shouldFindIndicatedAccountStatus() {
        Optional<AccountStatus> statusActive = accountStatusRepo.findByName(AccountStatusEnum.ACTIVE);
        Optional<AccountStatus> statusInactive = accountStatusRepo.findByName(AccountStatusEnum.INACTIVE);
        Optional<AccountStatus> statusDeleted = accountStatusRepo.findByName(AccountStatusEnum.DELETED);

        assertAll(
            () -> assertTrue(statusActive.isPresent(), "Active status should be present"),
            () -> assertTrue(statusInactive.isPresent(), "Inactive status should be present"),
            () -> assertTrue(statusDeleted.isPresent(), "Deleted status should be present")
        );
    }

    @Test
    @DisplayName("Should find indicated account with all its attributes")
    void shouldFindTestAdminAccount() {
        String emailAccount = "admin@gmail.com";
        String username = "admin";
        String password = "$2a$10$yOLpUxGWYWDSeBMVWd6wsOEivDTGtICsf.bxhcguqyMyAWh.9NjDG";
        LocalDateTime registrationDate = LocalDateTime.of(2026, 1, 1, 10, 0, 0);
        String registrationValidationCode = "drShnw";
        LocalDateTime registrationValidationDate = LocalDateTime.of(2026, 1, 1, 14, 0, 0);
        String passwordValidationCode = "CV9Kne";
        LocalDateTime passwordValidationDate = LocalDateTime.of(2026, 1, 1, 12, 0, 0);
        Long roleId = 1L;
        Long statusId = 1L;

        Optional<Account> account = AccountRepo.findById(emailAccount);
        Account foundAccount = account.orElse(null);

        assertTrue(account.isPresent(), "Account with email " + emailAccount + " should be present");
        assertAll(
            () -> assertEquals(foundAccount.getUsername(), username, "Username should be '"+username+"' for the admin accout"),
            () -> assertEquals(foundAccount.getPassword(), password, "Password should be '"+password+"' for the admin accout"),
            () -> assertEquals(foundAccount.getRegistrationDate(), registrationDate, "Registration date should be '"+registrationDate+"' for the admin accout"),
            () -> assertEquals(foundAccount.getRegistrationValidationCode().getCode(), registrationValidationCode, "Registration validation code should be '"+registrationValidationCode+"' for the admin accout"),
            () -> assertEquals(foundAccount.getRegistrationValidationCode().getCreationDate(), registrationValidationDate, "Registration validation date should be '"+registrationValidationDate+"' for the admin accout"),
            () -> assertEquals(foundAccount.getPasswordValidationCode().getCode(), passwordValidationCode, "Password validation code should be '"+passwordValidationCode+"' for the admin accout"),
            () -> assertEquals(foundAccount.getPasswordValidationCode().getCreationDate(), passwordValidationDate, "Password validation date should be '"+passwordValidationDate+"' for the admin accout"),
            () -> assertEquals(foundAccount.getRole().getId(), roleId, "Role ID should be '"+roleId+"' for the admin accout"),
            () -> assertEquals(foundAccount.getStatus().getId(), statusId, "Status ID should be '"+statusId+"' for the admin accout")
        );
    }

    @Test
    @DisplayName("Should find indicated account with all its attributes")
    void shouldFindTestUserAccount() {
        String emailAccount = "test@gmail.com";
        String username = "usuario";
        String password = "$2a$10$yOLpUxGWYWDSeBMVWd6wsOEivDTGtICsf.bxhcguqyMyAWh.9NjDG";
        LocalDateTime registrationDate = LocalDateTime.of(2026, 1, 1, 10, 5, 0);
        String registrationValidationCode = "5XAedR";
        LocalDateTime registrationValidationDate = LocalDateTime.of(2026, 1, 1, 15, 50, 0);
        String passwordValidationCode = "PL9YWK";
        LocalDateTime passwordValidationDate = LocalDateTime.of(2026, 1, 1, 15, 20, 0);
        Long roleId = 2L;
        Long statusId = 1L;

        Optional<Account> account = AccountRepo.findById(emailAccount);
        Account foundAccount = account.orElse(null);

        assertTrue(account.isPresent(), "Account with email " + emailAccount + " should be present");
        assertAll(
            () -> assertEquals(foundAccount.getUsername(), username, "Username should be '"+username+"' for the user accout"),
            () -> assertEquals(foundAccount.getPassword(), password, "Password should be '"+password+"' for the user accout"),
            () -> assertEquals(foundAccount.getRegistrationDate(), registrationDate, "Registration date should be '"+registrationDate+"' for the user accout"),
            () -> assertEquals(foundAccount.getRegistrationValidationCode().getCode(), registrationValidationCode, "Registration validation code should be '"+registrationValidationCode+"' for the user accout"),
            () -> assertEquals(foundAccount.getRegistrationValidationCode().getCreationDate(), registrationValidationDate, "Registration validation date should be '"+registrationValidationDate+"' for the user accout"),
            () -> assertEquals(foundAccount.getPasswordValidationCode().getCode(), passwordValidationCode, "Password validation code should be '"+passwordValidationCode+"' for the user accout"),
            () -> assertEquals(foundAccount.getPasswordValidationCode().getCreationDate(), passwordValidationDate, "Password validation date should be '"+passwordValidationDate+"' for the user accout"),
            () -> assertEquals(foundAccount.getRole().getId(), roleId, "Role ID should be '"+roleId+"' for the user accout"),
            () -> assertEquals(foundAccount.getStatus().getId(), statusId, "Status ID should be '"+statusId+"' for the user accout")
        );
    }

}