package com.curso.springboot.blog_app.dto;

import jakarta.validation.constraints.NotNull;

public record RoleDto(
        @NotNull
        String name,
        @NotNull
        String description
) {
}
