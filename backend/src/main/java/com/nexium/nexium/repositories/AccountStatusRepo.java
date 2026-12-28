package com.nexium.nexium.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nexium.nexium.model.entity.AccountStatus;
import com.nexium.nexium.model.enums.AccountStatusEnum;

@Repository
public interface AccountStatusRepo extends JpaRepository<AccountStatus, Long> {

    Optional<AccountStatus> findByName(AccountStatusEnum name);

}
