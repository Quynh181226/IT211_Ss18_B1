package com.session18_bai1.controller;

import com.session18_bai1.dto.AuthResponse;
import com.session18_bai1.dto.LoginRequest;
import com.session18_bai1.dto.RegisterRequest;
import com.session18_bai1.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        try {
            String thongBao = authService.register(request);
            return ResponseEntity.ok(Map.of("thongBao", thongBao));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("thongBao", e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        try {
            AuthResponse response = authService.login(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("thongBao", "Email hoặc mật khẩu không chính xác"));
        }
    }
}
