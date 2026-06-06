package com.example.baitap02_ss20.controller;

import com.example.baitap02_ss20.dto.AuthResponse;
import com.example.baitap02_ss20.dto.LoginRequest;
import com.example.baitap02_ss20.dto.LogoutResponse;
import com.example.baitap02_ss20.dto.RefreshRequest;
import com.example.baitap02_ss20.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/gallery/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody LoginRequest request
    ) {

        return authService.login(request);
    }

    @PostMapping("/refresh")
    public AuthResponse refresh(
            @RequestBody RefreshRequest request
    ) {

        return authService.refresh(request);
    }

    @PostMapping("/logout")
    public LogoutResponse logout(
            Authentication authentication
    ) {

        authService.logout(
                authentication.getName()
        );

        return new LogoutResponse(
                "Logout successful"
        );
    }
}