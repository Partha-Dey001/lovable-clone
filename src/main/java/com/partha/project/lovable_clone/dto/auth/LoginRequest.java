package com.partha.project.lovable_clone.dto.auth;

public record LoginRequest(
        String email,
        String password
) {
}
