package com.interviewhub.auth.controller;

import com.interviewhub.auth.service.AuthService;
import com.interviewhub.common.dto.request.LoginRequest;
import com.interviewhub.common.dto.request.RegisterRequest;
import com.interviewhub.common.dto.response.AuthenticationResponse;
import com.interviewhub.common.dto.response.UserProfileResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public AuthenticationResponse register(
            @Valid @RequestBody RegisterRequest request) {

        return authService.register(request);

    }

    @PostMapping("/login")
    public AuthenticationResponse login(
            @Valid @RequestBody LoginRequest request) {

        return authService.login(request);

    }
    @GetMapping("/me")
    public UserProfileResponse me() {
        return authService.getCurrentUser();
    }

    @PostMapping("/signout")
    public ResponseEntity<Void> logout() {

        authService.logout();

        return ResponseEntity.ok().build();
    }
}
