package org.abhinay.stockpulse.controller;

import jakarta.validation.Valid;
import org.abhinay.stockpulse.dto.RegisterRequest;
import org.abhinay.stockpulse.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    public AuthController(UserService userService)
    {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@Valid @RequestBody RegisterRequest request)
    {
        return userService.register(request.user(), request.password())
                .map(user->ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("username",user.getUsername())))
                .orElse(ResponseEntity.status(HttpStatus.CONFLICT).build());
    }
}