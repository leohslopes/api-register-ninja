package com.leonardo.apiregisterninja.controller;

import com.leonardo.apiregisterninja.dto.user.UpdateUserRequest;
import com.leonardo.apiregisterninja.dto.user.UserProfileResponse;
import com.leonardo.apiregisterninja.dto.user.UserRequest;
import com.leonardo.apiregisterninja.entity.User;
import com.leonardo.apiregisterninja.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @PostMapping
    public User create(
            @RequestBody UserRequest request) {

        return service.create(request);
    }

    @PutMapping("/profile")
    public User updateProfile(
            Authentication authentication,
            @RequestBody UpdateUserRequest request) {

        return service.updateProfile(
                authentication.getName(),
                request);
    }

    @GetMapping("/profile")
    public UserProfileResponse profile(
            Authentication authentication) {

        return service.getProfile(
                authentication.getName());
    }
}