package com.nexium.nexium.services;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nexium.nexium.dto.AccountDTO;
import com.nexium.nexium.exceptions.DuplicateResourceException;
import com.nexium.nexium.exceptions.InvalidValidationCodeException;
import com.nexium.nexium.exceptions.ResourceNotFoundException;
import com.nexium.nexium.model.embeddable.ValidationCode;
import com.nexium.nexium.model.entity.Account;
import com.nexium.nexium.model.entity.AccountRole;
import com.nexium.nexium.model.entity.AccountStatus;
import com.nexium.nexium.model.enums.AccountRoleEnum;
import com.nexium.nexium.model.enums.AccountStatusEnum;
import com.nexium.nexium.repositories.AccountRepo;
import com.nexium.nexium.repositories.AccountRoleRepo;
import com.nexium.nexium.repositories.AccountStatusRepo;


@Service
@Transactional(rollbackFor = Exception.class)
public class AccountService {

    private final EmailService emailService;
    private final AccountRepo accountRepo;
    private final AccountStatusRepo accountStatusRepo;
    private final AccountRoleRepo accountRoleRepo;

    public AccountService(EmailService emailService, AccountRepo accountRepo, 
    AccountStatusRepo accountStatusRepo, AccountRoleRepo accountRoleRepo) {
        this.emailService = emailService;
        this.accountRepo = accountRepo;
        this.accountStatusRepo = accountStatusRepo;
        this.accountRoleRepo = accountRoleRepo;
    }

    /**
     * Generates a random alphanumeric code of length n
     * @param n The length of the code to generate
     * @return A random alphanumeric code of length n
     */
    public String generateCode(int n) {
        StringBuilder code = new StringBuilder();
        String chars = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        for (int i = 0; i < n; i++) {
            code.append(chars.charAt((int) (Math.random() * chars.length())));
        }
        return code.toString();
    }

    /**
     * Generates a validation code
     * @return A new validation code
     */
    public ValidationCode generateValidationCode() {
        return ValidationCode.builder()
                .code(generateCode(6))
                .creationDate(LocalDateTime.now())
                .build();
    }

    /**
     * Encrypts the password
     * @param password The password to encrypt
     * @return The encrypted password
     */
    private String encryptPassword(String password) {
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        return passwordEncoder.encode(password);
    }

    /**
     * Creates a new account
     * @param accountDTO The account information
     * @return The email of the created account
     * @throws DuplicateResourceException If an account with the same email already exists in the database
     */
    public String createAccount(AccountDTO accountDTO) throws DuplicateResourceException {
        if (accountRepo.existsById(accountDTO.email())) {
            throw new DuplicateResourceException("Account with email " + accountDTO.email() + " already exists.");
        }
        Optional<AccountStatus> status = accountStatusRepo.findByName(AccountStatusEnum.INACTIVE);
        if (status.isEmpty()) {
            throw new IllegalStateException("Account status INACTIVE not found in the database.");
        }
        Optional<AccountRole> role = accountRoleRepo.findByName(AccountRoleEnum.USER);
        if (role.isEmpty()) {
            throw new IllegalStateException("Account role USER not found in the database.");
        }
        ValidationCode validationCode = generateValidationCode();
        Account account = Account.builder()
                .email(accountDTO.email())
                .username(accountDTO.username())
                .password(encryptPassword(accountDTO.password()))
                .registrationDate(LocalDateTime.now())
                .registrationValidationCode(validationCode)
                .status(status.get())
                .role(role.get())
                .build();
        String email = accountRepo.save(account).getEmail();
        emailService.sendRegistrationValidationEmail(email, accountDTO.username(),validationCode.getCode());
        return email;
    }

    public boolean isCodeExpired(LocalDateTime creationDate, int expirationMinutes) {
        LocalDateTime expirationDate = creationDate.plusMinutes(expirationMinutes);
        return LocalDateTime.now().isAfter(expirationDate);
    }

    public String activateAccount(String email,String validationCode) throws ResourceNotFoundException, InvalidValidationCodeException {
        if (!accountRepo.existsById(email)) {
            throw new ResourceNotFoundException("Account with email " + email + " doesn't exist.");
        }
        Account account = accountRepo.findById(email).get();
        if (!account.getRegistrationValidationCode().getCode().equals(validationCode)) {
            throw new InvalidValidationCodeException("Invalid validation code.");
        }
        if (isCodeExpired(account.getRegistrationValidationCode().getCreationDate(), 15)) {
            throw new InvalidValidationCodeException("Validation code has expired.");
        }
        Optional<AccountStatus> status = accountStatusRepo.findByName(AccountStatusEnum.ACTIVE);
        if (status.isEmpty()) {
            throw new IllegalStateException("Account status ACTIVE not found in the database.");
        }
        account.setStatus(accountStatusRepo.findByName(AccountStatusEnum.ACTIVE).get());
        return account.getEmail();
    }

}
