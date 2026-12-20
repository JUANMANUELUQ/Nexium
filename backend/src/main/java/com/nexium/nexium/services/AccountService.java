package com.nexium.nexium.services;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

    public String generateCode(int n) {
        StringBuilder code = new StringBuilder();
        String chars = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        for (int i = 0; i < n; i++) {
            code.append(chars.charAt((int) (Math.random() * chars.length())));
        }
        return code.toString();
    }

    public ValidationCode generateValidationCode() {
        return ValidationCode.builder()
                .code(generateCode(6))
                .creationDate(LocalDateTime.now())
                .build();
    }

    private String encryptPassword(String password) {
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        return passwordEncoder.encode(password);
    }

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

}
