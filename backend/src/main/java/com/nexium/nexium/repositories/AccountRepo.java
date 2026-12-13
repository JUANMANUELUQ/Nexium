package com.nexium.nexium.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nexium.nexium.model.entity.Account;

@Repository
public interface AccountRepo extends JpaRepository<Account, String>{

}
