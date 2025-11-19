// com.example.catsspringapi.dto.UpdateCatDto.java
package com.example.catsspringapi.dto;

import jakarta.validation.constraints.*;
import java.util.Optional;

public record UpdateCatDto(
        @Size(min = 1, max = 255, message = "Имя не может быть пустым и не более 255 символов")
        String name,

        @Min(value = 1, message = "Возраст должен быть не меньше 1")
        @Max(value = 30, message = "Возраст не может превышать 30 лет")
        Integer age,

        @Size(max = 256, message = "Порода не более 256 символов")
        String breed
) {
    public boolean hasName() { return name != null && !name.isBlank(); }
    public boolean hasAge()  { return age != null; }
    public boolean hasBreed() { return breed != null && !breed.isBlank(); }
}