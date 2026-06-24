package com.leonardo.apiregisterninja.dto.user;

import java.time.LocalDateTime;

public record UserResponse(
        Long id,
        String name,
        String email,
        String gender,
        String photo,
        LocalDateTime createDate
) {
}