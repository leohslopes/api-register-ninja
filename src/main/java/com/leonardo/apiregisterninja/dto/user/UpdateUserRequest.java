package com.leonardo.apiregisterninja.dto.user;

public record UpdateUserRequest(
        String name,
        String gender,
        String photo
) {
}
