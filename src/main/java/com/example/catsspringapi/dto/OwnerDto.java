package com.example.catsspringapi.dto;

public record OwnerDto(
        Long id,
        String fullName,
        String phone,
        String email,
        String address
) {}
