package com.example.suppliermanagementservice.repository;

import com.example.suppliermanagementservice.model.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Integer>, JpaSpecificationExecutor<UserEntity> {


    Optional<UserEntity> findByEmail(String email);


}
