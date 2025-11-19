package com.example.catsspringapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateOwnerDto(
        @NotBlank @Size(max=256) String fullName,
        @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Неверный формат телефона") String phone,
        @Email String email,
        String address
) {}
