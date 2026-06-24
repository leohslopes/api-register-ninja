package com.leonardo.apiregisterninja.controller;

import com.leonardo.apiregisterninja.dto.auth.LoginRequest;
import com.leonardo.apiregisterninja.dto.auth.LoginResponse;
import com.leonardo.apiregisterninja.dto.user.UserProfileResponse;
import com.leonardo.apiregisterninja.entity.User;
import com.leonardo.apiregisterninja.repository.UserRepository;
import com.leonardo.apiregisterninja.service.JwtService;
import com.leonardo.apiregisterninja.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository repository;
    private final JwtService jwtService;
    private final PasswordEncoder encoder;
    private final UserService service;

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        User user = repository
                .findByEmail(request.email())
                .orElseThrow();

        if (!encoder.matches(
                request.password(),
                user.getPassword())) {

            throw new RuntimeException(
                    "Usuário ou senha inválidos");
        }

        return new LoginResponse(
                jwtService.generateToken(
                        user.getEmail()));
    }
}
