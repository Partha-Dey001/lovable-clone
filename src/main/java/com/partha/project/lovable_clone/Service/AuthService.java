package com.partha.project.lovable_clone.Service;

import com.partha.project.lovable_clone.dto.auth.AuthResponse;
import com.partha.project.lovable_clone.dto.auth.LoginRequest;
import com.partha.project.lovable_clone.dto.auth.SignupRequest;

public interface AuthService {
    AuthResponse signup(SignupRequest request);

    AuthResponse login(LoginRequest request);
}
