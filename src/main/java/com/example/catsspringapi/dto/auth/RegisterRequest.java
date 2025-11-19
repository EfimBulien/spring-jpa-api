package com.example.catsspringapi.dto.auth;

import jakarta.validation.constraints.*;

public record RegisterRequest(
        @NotBlank @Size(min = 3, max = 256) String username,
        @NotBlank @Size(min = 6, max = 256) String password,
        @NotBlank @Email @Size(max = 256) String email
) {}