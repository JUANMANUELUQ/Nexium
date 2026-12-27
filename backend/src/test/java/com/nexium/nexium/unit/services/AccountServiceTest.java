package com.nexium.nexium.unit.services;

import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.nexium.nexium.dto.AccountDTO;
import com.nexium.nexium.exceptions.DuplicateResourceException;
import com.nexium.nexium.model.embeddable.ValidationCode;
import com.nexium.nexium.model.entity.Account;
import com.nexium.nexium.model.entity.AccountRole;
import com.nexium.nexium.model.entity.AccountStatus;
import com.nexium.nexium.model.enums.AccountRoleEnum;
import com.nexium.nexium.model.enums.AccountStatusEnum;
import com.nexium.nexium.repositories.AccountRepo;
import com.nexium.nexium.repositories.AccountRoleRepo;
import com.nexium.nexium.repositories.AccountStatusRepo;
import com.nexium.nexium.services.AccountService;
import com.nexium.nexium.services.EmailService;

@ExtendWith(MockitoExtension.class)
public class AccountServiceTest {

    @Mock
    private AccountRepo accountRepo;
    @Mock
    private AccountStatusRepo accountStatusRepo;
    @Mock
    private AccountRoleRepo accountRoleRepo;
    @InjectMocks
    private AccountService accountService;
    @Mock
    private EmailService emailService;

    @Test
    @DisplayName("Should generated code have indicated format")
    void shouldGeneratedCodeHaveIndicatedFormat() {

        int sizeCode = 6;
        String generatedCode;

        for (int i = 0; i < 1000; i++) {
            generatedCode = accountService.generateCode(sizeCode);

            assertEquals(sizeCode, generatedCode.length(), "Generated code should have length of " + sizeCode);
            assertTrue(generatedCode.matches("[A-Za-z0-9]+"), "Generated code should contain only letters and digits");
        }
    }

    @Test
    @DisplayName("Should generated code have indicated format")
    void shouldGeneratedCodeObjectHaveIndicatedFormat() {
        
        String generatedCode;
        LocalDateTime now,min,max;
        ValidationCode validationCode;

        for (int i = 0; i < 1000; i++) {
            validationCode=accountService.generateValidationCode();
            now=LocalDateTime.now();
            min=now.minusSeconds(1);
            max=now.plusSeconds(1);
            generatedCode=validationCode.getCode();

            assertTrue(generatedCode.matches("[A-Za-z0-9]+"), "Generated code should contain only letters and digits");
            assertTrue(validationCode.getCreationDate().isAfter(min) && validationCode.getCreationDate().isBefore(max), "Date of creation should have at least 1 second of difference with the current date");
        }
    }

    @Test
    @DisplayName("Should give exception when user is duplicated")
    void shouldGiveExceptionWhenUserIsDuplicated() {
        String email="test@gmail.com";
        AccountDTO accountDTO=new AccountDTO(email,"","");
        when(accountRepo.existsById(email))
                .thenReturn(true);

        DuplicateResourceException exception = assertThrows(
        DuplicateResourceException.class,
                () -> accountService.createAccount(accountDTO),
                "Unexpected exception type thrown"
        );
        assertEquals(
                "Account with email " + email + " already exists.",
                exception.getMessage(),
                "Exception message should match the expected message"
        );

    }

    @Test
    @DisplayName("Should give exception when inactive status is not found")
    void shouldGiveExceptionWhenInactiveStatusIsNotFound() {
        AccountDTO accountDTO=new AccountDTO("","","");
        when(accountRepo.existsById(""))
                .thenReturn(false);
        when(accountStatusRepo.findByName(AccountStatusEnum.INACTIVE))
                .thenReturn(Optional.empty());

        IllegalStateException exception = assertThrows(
        IllegalStateException.class,
                () -> accountService.createAccount(accountDTO),
                "Unexpected exception type thrown"
                );
        assertEquals(
                "Account status INACTIVE not found in the database.",
                exception.getMessage(),
                "Exception message should match the expected message"
        );
    }

    @Test
    @DisplayName("Should give exception when user role is not found")
    void shouldGiveExceptionWhenUserRoleIsNotFound() {
        AccountDTO accountDTO=new AccountDTO("","","");
        when(accountRepo.existsById(""))
                .thenReturn(false);
        when(accountStatusRepo.findByName(AccountStatusEnum.INACTIVE))
                .thenReturn(Optional.of(new AccountStatus()));
        when(accountRoleRepo.findByName(AccountRoleEnum.USER))
                .thenReturn(Optional.empty());

        IllegalStateException exception = assertThrows(
        IllegalStateException.class,
                () -> accountService.createAccount(accountDTO),
                "Unexpected exception type thrown"
                );
        assertEquals(
                "Account role USER not found in the database.",
                exception.getMessage(),
                "Exception message should match the expected message"
        );
    }

    @Test
    @DisplayName("should create an account")
    void shouldcreateAccount() {
        String email="test@gmail.com";
        String result="";
        AccountDTO accountDTO=new AccountDTO(email,"","");
        when(accountRepo.existsById(email))
                .thenReturn(false);
        when(accountStatusRepo.findByName(AccountStatusEnum.INACTIVE))
                .thenReturn(Optional.of(new AccountStatus()));
        when(accountRoleRepo.findByName(AccountRoleEnum.USER))
                .thenReturn(Optional.of(new AccountRole()));  
        when(accountRepo.save(any(Account.class)))
                .thenReturn(Account.builder().email(email).build());      

        try {
            result = accountService.createAccount(accountDTO);
        } catch (DuplicateResourceException ex) {
            Assertions.fail("DuplicateResourceException should not be thrown");
        }

        verify(emailService).sendRegistrationValidationEmail(eq(email), eq(accountDTO.username()), any(String.class));
        assertEquals(email, result, "Account email should match the input email");
    }

}
