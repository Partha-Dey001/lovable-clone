package com.partha.project.lovable_clone.controller;

import com.partha.project.lovable_clone.Service.AuthService;
import com.partha.project.lovable_clone.Service.UserService;
import com.partha.project.lovable_clone.dto.auth.AuthResponse;
import com.partha.project.lovable_clone.dto.auth.LoginRequest;
import com.partha.project.lovable_clone.dto.auth.SignupRequest;
import com.partha.project.lovable_clone.dto.auth.UserProfileResponse;
import com.partha.project.lovable_clone.dto.project.ProjectResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private AuthService authService;
    private UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(SignupRequest request) {
        return ResponseEntity.ok(authService.signup(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @GetMapping("/me")
    public ResponseEntity<UserProfileResponse> getProfile() {
        Long userId = 1L;
        return ResponseEntity.ok(userService.getProfile(userId));
    }
}
