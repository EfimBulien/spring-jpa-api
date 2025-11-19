package com.example.catsspringapi.dto;

import lombok.Getter;


public record CatDto(
        @Getter Long id,
        @Getter String name,
        @Getter Integer age,
        @Getter String breed
) {}