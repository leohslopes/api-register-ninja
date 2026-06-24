package com.leonardo.apiregisterninja.dto.auth;

public record LoginRequest(
        String email,
        String password
) {
}