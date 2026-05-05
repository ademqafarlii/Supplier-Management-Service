package com.example.suppliermanagementservice.controller;

import com.example.suppliermanagementservice.aop.customAnnotation.ConsoleLog;
import com.example.suppliermanagementservice.model.dto.auth.AuthenticationRequest;
import com.example.suppliermanagementservice.model.dto.auth.AuthenticationResponse;
import com.example.suppliermanagementservice.model.dto.auth.RegisterRequest;
import com.example.suppliermanagementservice.model.dto.auth.ForgotPasswordRequest;
import com.example.suppliermanagementservice.model.dto.auth.ResetPasswordRequest;
import com.example.suppliermanagementservice.model.dto.auth.VerifyOtpRequest;
import com.example.suppliermanagementservice.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationService authenticationService;


    @PostMapping("/register")
    @ConsoleLog(value = "user registration")
    public AuthenticationResponse register(@RequestBody RegisterRequest registerRequest) {
        return authenticationService.register(registerRequest);
    }

    @PostMapping("/authenticate")
    @ConsoleLog(value = "login")
    public AuthenticationResponse authenticate(@RequestBody AuthenticationRequest authenticationRequest) {
        return authenticationService.authenticate(authenticationRequest);
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@RequestBody ForgotPasswordRequest request) {
        authenticationService.forgotPassword(request);
        return ResponseEntity.ok("OTP code has been sent to your email address.");
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestBody ResetPasswordRequest request) {
        authenticationService.resetPassword(request);
        return ResponseEntity.ok("Password updated successfully.");
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(@RequestBody VerifyOtpRequest request) {
        authenticationService.verifyOtp(request);
        return ResponseEntity.ok("OTP code verified successfully.");
    }
}
