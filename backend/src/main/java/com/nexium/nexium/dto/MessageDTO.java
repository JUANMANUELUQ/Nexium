package com.nexium.nexium.dto;

public record MessageDTO<T>(
        boolean error,
        T reply
) {
}