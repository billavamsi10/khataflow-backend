package com.flow.controller;

import com.flow.dto.AuthResponse;
import com.flow.dto.LoginRequest;
import com.flow.dto.RegisterRequest;
import com.flow.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest req) {
        AuthResponse res = authService.register(req);
        return res.isSuccess() ? ResponseEntity.ok(res) : ResponseEntity.badRequest().body(res);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest req) {
        AuthResponse res = authService.login(req);
        return res.isSuccess() ? ResponseEntity.ok(res) : ResponseEntity.status(401).body(res);
    }

    // With JWT, logout is handled client-side by discarding the token.
    // This endpoint exists for compatibility.
    @PostMapping("/logout")
    public ResponseEntity<String> logout() {
        return ResponseEntity.ok("Logged out");
    }
}