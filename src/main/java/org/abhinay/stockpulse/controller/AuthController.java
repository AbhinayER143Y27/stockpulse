package org.abhinay.stockpulse.controller;

import jakarta.validation.Valid;
import org.abhinay.stockpulse.dto.RegisterRequest;
import org.abhinay.stockpulse.service.JwtService;
import org.abhinay.stockpulse.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthenticationManager getAuthenticationManager () {
        return authenticationManager;
    }

    public JwtService jwtService(){return jwtService;}
    public AuthController(UserService userService, AuthenticationManager authenticationManager, JwtService jwtService)
    {
        this.userService = userService;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@Valid @RequestBody RegisterRequest request)
    {
        return userService.register(request.user(), request.password())
                .map(user->ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("username",user.getUsername())))
                .orElse(ResponseEntity.status(HttpStatus.CONFLICT).build());
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String,String>> login(@Valid @RequestBody LoginRequest request)
    {
        org.springframework.security.core.Authentication authentication = authenticationManager.
                authenticate(new UsernamePasswordAuthenticationToken(request.user(), request.password()));
        String Token = jwtService.generateToken(authentication.getName());
        return ResponseEntity.ok(Map.of("token", Token));
    }
}