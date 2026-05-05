package com.example.suppliermanagementservice.model.dto.auth;

import lombok.Data;

@Data
public class VerifyOtpRequest {
    private String email;
    private Integer otp;
}