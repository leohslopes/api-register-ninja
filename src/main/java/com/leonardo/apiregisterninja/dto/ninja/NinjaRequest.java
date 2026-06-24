package com.leonardo.apiregisterninja.dto.ninja;

public record NinjaRequest(
        String name,
        String ranking,
        Integer age,
        String village,
        String photo,
        Long userId
) {
}
