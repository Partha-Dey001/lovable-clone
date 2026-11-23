package com.partha.project.lovable_clone.controller;

import com.partha.project.lovable_clone.Service.AuthService;
import com.partha.project.lovable_clone.dto.auth.AuthResponse;
import com.partha.project.lovable_clone.dto.auth.SignupRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private AuthService authService;

    public ResponseEntity<AuthResponse> signup(SignupRequest request) {
        return ResponseEntity.ok(authService.signup(request));
    }
}
