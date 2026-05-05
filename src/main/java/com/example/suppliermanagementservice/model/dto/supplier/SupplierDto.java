package com.example.suppliermanagementservice.model.dto.supplier;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

public class SupplierDto {

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Request {

        @NotBlank(message = "Supplier name is required")
        private String name;

        @Email(message = "Invalid email format")
        private String email;

        private String phone;

        private String address;

        private String contactPerson;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Response {

        private Long id;
        private String name;
        private String email;
        private String phone;
        private String address;
        private String contactPerson;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }
}
