package com.example.catsspringapi.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateCatDto(
        @NotBlank @Size(max = 256, message = "Имя не может быть длиннее 256 символов")
        String name,

        @Min(value = 1, message = "Возраст должен быть не меньше 1")
        @Max(value = 30, message = "Возраст не может превышать 30 лет")
        Integer age,

        @Size(max = 256, message = "Порода не может быть длиннее 256 символов")
        String breed
) {}