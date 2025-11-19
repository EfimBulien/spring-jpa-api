package com.example.catsspringapi.controller;

import com.example.catsspringapi.domain.User;
import com.example.catsspringapi.dto.*;
import com.example.catsspringapi.dto.auth.AuthResponse;
import com.example.catsspringapi.dto.auth.LoginRequest;
import com.example.catsspringapi.dto.auth.RegisterRequest;
import com.example.catsspringapi.service.JwtService;
import com.example.catsspringapi.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
@Tag(name = "Аутентификация", description = "Регистрация и вход пользователей")
public class UserController {
    private final UserService userService;
    private final JwtService jwtService;

    @Operation(summary = "Регистрация нового пользователя")
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        User user = userService.register(request);
        String token = jwtService.generateToken(user);

        return ResponseEntity.ok(new AuthResponse(
                token,
                user.getUsername(),
                user.getEmail()
        ));
    }

    @Operation(summary = "Вход (аутентификация) пользователя")
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        User user = userService.findByUsername(request.username());

        if (!userService.checkPassword(request.password(), user.getPassword())) {
            throw new IllegalArgumentException("Неверный логин или пароль");
        }

        if (Boolean.FALSE.equals(user.getIsActive())) {
            throw new IllegalArgumentException("Аккаунт деактивирован");
        }

        String token = jwtService.generateToken(user);

        return ResponseEntity.ok(new AuthResponse(
                token,
                user.getUsername(),
                user.getEmail()
        ));
    }

    @Operation(summary = "Получить данные текущего пользователя (по JWT)")
    @GetMapping("/me")
    public ResponseEntity<AuthResponse> getMe(@RequestHeader("Authorization") String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(401).build();
        }

        String token = authHeader.substring(7);
        String username = jwtService.extractUsername(token);
        User user = userService.findByUsername(username);

        return ResponseEntity.ok(new AuthResponse(
                null,
                user.getUsername(),
                user.getEmail()
        ));
    }
}
