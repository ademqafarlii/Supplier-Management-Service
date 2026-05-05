package com.example.suppliermanagementservice.repository;

import com.example.suppliermanagementservice.model.entity.OtpEntity;
import com.example.suppliermanagementservice.model.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OtpRepository extends JpaRepository<OtpEntity, Integer> {
    Optional<OtpEntity> findByUser(UserEntity user);
    Optional<OtpEntity> findByOtpCodeAndUser(Integer otpCode, UserEntity user);
}