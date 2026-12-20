package com.nexium.nexium.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nexium.nexium.model.entity.AccountRole;
import com.nexium.nexium.model.enums.AccountRoleEnum;

@Repository
public interface AccountRoleRepo extends JpaRepository<AccountRole, Long> {

    Optional<AccountRole> findByName(AccountRoleEnum name);

}
