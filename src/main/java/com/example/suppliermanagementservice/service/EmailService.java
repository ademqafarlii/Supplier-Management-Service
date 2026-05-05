package com.example.suppliermanagementservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender javaMailSender;

    @Value("${app.mail.username}")
    private String senderEmail;

    public void sendOtpEmail(String toEmail, Integer otpCode) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(senderEmail);
        message.setTo(toEmail);
        message.setSubject("Supplier Management - Password Reset Code");
        message.setText("Hello,\n\nYour verification code: " + otpCode +
                        "\nThis code is valid for 5 minutes.\n\nBest regards,\nSupplier Management Team");
        javaMailSender.send(message);
    }
}