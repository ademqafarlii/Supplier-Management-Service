package com.example.suppliermanagementservice.service.impl;

import com.example.suppliermanagementservice.exceptions.EmailAlreadyInUseException;
import com.example.suppliermanagementservice.model.dto.auth.AuthenticationRequest;
import com.example.suppliermanagementservice.model.dto.auth.AuthenticationResponse;
import com.example.suppliermanagementservice.model.dto.auth.RegisterRequest;
import com.example.suppliermanagementservice.model.dto.auth.ForgotPasswordRequest;
import com.example.suppliermanagementservice.model.dto.auth.ResetPasswordRequest;
import com.example.suppliermanagementservice.model.dto.auth.VerifyOtpRequest;
import com.example.suppliermanagementservice.model.entity.OtpEntity;
import com.example.suppliermanagementservice.model.entity.UserEntity;
import com.example.suppliermanagementservice.model.enums.Role;
import com.example.suppliermanagementservice.repository.OtpRepository;
import com.example.suppliermanagementservice.repository.UserRepository;
import com.example.suppliermanagementservice.security.JWTService;
import com.example.suppliermanagementservice.service.AuthenticationService;
import com.example.suppliermanagementservice.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final JWTService jwtService;
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final OtpRepository otpRepository;
    private final EmailService emailService;



    @Override
    public AuthenticationResponse register(RegisterRequest registerRequest) {
        Optional<UserEntity> existingUser = userRepository.findByEmail(registerRequest.getEmail());
        if (existingUser.isPresent()){
            throw new EmailAlreadyInUseException("Email already exists");
        }
        var user = UserEntity.builder()
                .fullName(registerRequest.getFullName())
                .email(registerRequest.getEmail())
                .password(bCryptPasswordEncoder.encode(registerRequest.getPassword()))
                .role(Role.USER)
                .build();
        userRepository.save(user);
        var jwtToken = jwtService.generateToken(user);
        return AuthenticationResponse.builder()
                .token("Login for token")
                .build();
    }

    @Override
    public AuthenticationResponse authenticate(AuthenticationRequest authenticationRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        authenticationRequest.getEmail(),
                        authenticationRequest.getPassword()
                )
        );
        var user = userRepository.findByEmail(authenticationRequest.getEmail())
                .orElseThrow();
        var jwtToken = jwtService.generateToken(user);
        return AuthenticationResponse.builder()
                .token(jwtToken)
                .build();
    }

    @Override
    public void forgotPassword(ForgotPasswordRequest request) {
        UserEntity user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + request.getEmail()));

        int otp = new Random().nextInt(900000) + 100000;

        OtpEntity otpEntity = otpRepository.findByUser(user)
                .orElse(OtpEntity.builder().user(user).build());

        otpEntity.setOtpCode(otp);
        otpEntity.setExpirationTime(LocalDateTime.now().plusMinutes(5));

        otpRepository.save(otpEntity);

        emailService.sendOtpEmail(user.getEmail(), otp);
    }

    @Override
    public void resetPassword(ResetPasswordRequest request) {
        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            throw new RuntimeException("Passwords do not match.");
        }

        UserEntity user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("User not found."));

        OtpEntity otpEntity = otpRepository.findByOtpCodeAndUser(request.getOtp(), user)
                .orElseThrow(() -> new RuntimeException("Invalid OTP code."));

        if (otpEntity.getExpirationTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP code has expired.");
        }

        user.setPassword(bCryptPasswordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);

        otpRepository.delete(otpEntity);
    }

    @Override
    public void verifyOtp(VerifyOtpRequest request) {
        UserEntity user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("User not found."));

        OtpEntity otpEntity = otpRepository.findByOtpCodeAndUser(request.getOtp(), user)
                .orElseThrow(() -> new RuntimeException("Invalid OTP code."));

        if (otpEntity.getExpirationTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP code has expired.");
        }
    }
}

