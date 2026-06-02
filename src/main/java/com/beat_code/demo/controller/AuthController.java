package com.beat_code.demo.controller;

import com.beat_code.demo.dto.authDTOs.ChangePasswordRequestDto;
import com.beat_code.demo.dto.authDTOs.ForgotPasswordRequestDto;
import com.beat_code.demo.dto.authDTOs.LoginRequestDto;
import com.beat_code.demo.dto.authDTOs.ResetPasswordRequestDto;

import com.beat_code.demo.dto.userDTOs.UserRequestDto;
import com.beat_code.demo.dto.userDTOs.UserResponseDto;

import com.beat_code.demo.service.AuthService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> register(
            @RequestBody UserRequestDto userRequestDto
            ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                authService.register(userRequestDto)
        );
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponseDto> login(
            @RequestBody LoginRequestDto loginRequestDto
            ) {
        return ResponseEntity.ok(authService.login(loginRequestDto));
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponseDto> me() {
        return ResponseEntity.ok(authService.getCurrentUser());
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<Map<String, Object>> forgotPassword(
            @RequestBody ForgotPasswordRequestDto requestDto
            ) {
        authService.forgotPassword(requestDto);
        return ResponseEntity.ok(Map.of("message", "email sent"));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<Map<String, Object>> resetPassword(
            @RequestBody ResetPasswordRequestDto requestDto
            ) {
        authService.resetPassword(requestDto);
        return ResponseEntity.ok(Map.of("message", "password updated"));
    }

    @PostMapping("/change-password")
    public ResponseEntity<Map<String, Object>> changePassword(
            @RequestBody ChangePasswordRequestDto requestDto
            ) {
        authService.changePassword(requestDto);
        return ResponseEntity.ok(Map.of("message", "password changed"));
    }

    @GetMapping("/activate-account")
    public ResponseEntity<Map<String, Object>> activateAccount(
            @RequestParam String token
    ) {
        authService.activateAccount(token);
        return ResponseEntity.ok(Map.of("message", "account activated"));
    }

}
