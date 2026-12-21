package com.chudo.DigitalDiary.controller;

import com.chudo.DigitalDiary.dto.auth.AuthResponse;
import com.chudo.DigitalDiary.dto.auth.LoginRequest;
import com.chudo.DigitalDiary.dto.auth.RegisterRequest;
import com.chudo.DigitalDiary.service.AuthService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    Logger logger = LoggerFactory.getLogger(AuthController.class);

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<AuthResponse> register(
            @Valid @RequestBody RegisterRequest request) {
        logger.info("Received POST /api/auth/register: {}", request.username());
        AuthResponse response = authService.register(request);
        ResponseCookie cookie = ResponseCookie.from("jwt", response.token())
                .httpOnly(true)
                .secure(false) // true на проде с HTTPS
                .path("/")
                .maxAge(Duration.ofMinutes(10))
                .sameSite("Lax")
                .build();
        return ResponseEntity
                .ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        ResponseCookie cookie = ResponseCookie.from("jwt", response.token())
                .httpOnly(true)
                .secure(false) // true на проде с HTTPS
                .path("/")
                .maxAge(Duration.ofMinutes(10))
                .sameSite("Lax")
                .build();
        return ResponseEntity
                .ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(response);
    }
}

