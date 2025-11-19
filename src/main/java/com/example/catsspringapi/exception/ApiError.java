package com.example.catsspringapi.exception;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.time.LocalDateTime;
import java.util.Map;

public record ApiError(
        int status,
        String message,
        Map<String, String> errors
) {
    @Contract(" -> new")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    public @NotNull LocalDateTime timestamp() {
        return LocalDateTime.now();
    }
}
