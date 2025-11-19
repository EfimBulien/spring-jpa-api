package com.example.catsspringapi.dto;

import jakarta.validation.constraints.*;

public record UpdateOwnerDto(
        @Size(max = 256, message = "ФИО не более 256 символов")
        @Pattern(
                regexp = "^[A-Za-zА-Яа-яЁё\\s'\\-.]+$",
                message = "Допустимо только буквы, пробелы, дефисы, точки и апострофы"
        )
        String fullName,

        @Pattern(
                regexp = "^\\+?[0-9]{10,20}$",
                message = "Допустимо + и 10–20 цифр (например: +79991234567)"
        )
        @Size(max = 20, message = "Телефон не более 20 символов")
        String phone,

        @Email(message = "Некорректный email")
        @Size(max = 256, message = "Email не более 256 символов")
        String email,

        @Size(max = 512, message = "Адрес не более 512 символов")
        @Pattern(
                regexp = "^[A-Za-zА-Яа-яЁё0-9\\s,.'\\-/№]+$",
                message = "Допустимо только буквы, цифры, пробелы, запятые, точки, дефисы, /, №"
        )
        String address
) {
    public boolean hasFullName() { return fullName != null && !fullName.isBlank(); }
    public boolean hasPhone()    { return phone != null && !phone.isBlank(); }
    public boolean hasEmail()    { return email != null && !email.isBlank(); }
    public boolean hasAddress()  { return address != null && !address.isBlank(); }
}