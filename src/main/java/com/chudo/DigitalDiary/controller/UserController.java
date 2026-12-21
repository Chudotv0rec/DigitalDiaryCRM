package com.chudo.DigitalDiary.controller;

import com.chudo.DigitalDiary.entity.UserEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    Logger logger = LoggerFactory.getLogger(UserController.class);

    @GetMapping("/info")
    public Map<String, Object> getCurrentUserData(
            Authentication authentication) {

        UserEntity user = (UserEntity) authentication.getPrincipal();

        return Map.of(
                "id", user.getId(),
                "email", user.getUsername(),
                "role", user.getRole().name()
        );
    }

    @GetMapping("/admin")
    public Map<String, String> admin() {

        return Map.of(
                "message",
                "Welcome, administrator!"
        );
    }
}

