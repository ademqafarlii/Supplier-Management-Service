package com.example.suppliermanagementservice.service;


import com.example.suppliermanagementservice.model.dto.auth.AuthenticationRequest;
import com.example.suppliermanagementservice.model.dto.auth.AuthenticationResponse;
import com.example.suppliermanagementservice.model.dto.auth.RegisterRequest;
import com.example.suppliermanagementservice.model.dto.auth.ForgotPasswordRequest;
import com.example.suppliermanagementservice.model.dto.auth.ResetPasswordRequest;
import com.example.suppliermanagementservice.model.dto.auth.VerifyOtpRequest;

public interface AuthenticationService {

    AuthenticationResponse register(RegisterRequest registerRequest);

    AuthenticationResponse authenticate(AuthenticationRequest authenticationRequest);

    void forgotPassword(ForgotPasswordRequest request);

    void resetPassword(ResetPasswordRequest request);

    void verifyOtp(VerifyOtpRequest request);

}
