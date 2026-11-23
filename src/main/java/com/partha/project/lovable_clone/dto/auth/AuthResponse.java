package com.partha.project.lovable_clone.dto.auth;

public record AuthResponse(
        String token,
        UserProfileResponse user)
{

}
