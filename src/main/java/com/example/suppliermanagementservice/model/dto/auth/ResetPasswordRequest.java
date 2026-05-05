package com.example.suppliermanagementservice.model.dto.auth;

import lombok.Data;

@Data
public class ResetPasswordRequest {
    private String email;
    private Integer otp;
    private String newPassword;
    private String confirmPassword;
}