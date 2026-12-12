package com.nexium.nexium.model;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ValidationCode {

    private String code;
    private LocalDateTime creationDate;

    @Builder
    public ValidationCode(String code, LocalDateTime creationDate) {
        this.code = code;
        this.creationDate = creationDate;
    }

}
