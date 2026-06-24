package com.leonardo.apiregisterninja.dto.user;

public record UserProfileResponse(
        Long id,
        String name,
        String email,
        String gender,
        String photo
) {
}
