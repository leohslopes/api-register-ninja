package com.leonardo.apiregisterninja.dto.ninja;

import java.time.LocalDateTime;

public record NinjaResponse(
        Long id,
        String name,
        String ranking,
        Integer age,
        String village,
        String photo,
        LocalDateTime createDate
) {
}
