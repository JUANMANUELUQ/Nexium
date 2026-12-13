package com.nexium.nexium.model.embeddable;

import java.time.LocalDateTime;

import jakarta.persistence.Embeddable;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Embeddable
public class ValidationCode {

    private String code;
    private LocalDateTime creationDate;

    @Builder
    public ValidationCode(String code, LocalDateTime creationDate) {
        this.code = code;
        this.creationDate = creationDate;
    }

}
