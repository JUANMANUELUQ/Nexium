package com.nexium.nexium.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AccountRole {

    private Long id;
    private AccountRoleEnum name;

    @Builder
    public AccountRole(Long id, AccountRoleEnum name) {
        this.id = id;
        this.name = name;
    }
}
