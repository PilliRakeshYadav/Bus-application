package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.LoginEntity;

public interface LoginRepository extends JpaRepository<LoginEntity, Long> {

    Optional<LoginEntity> findByUsernameAndPassword(String username, String password);

    boolean existsByUsername(String username);
    
    Optional<LoginEntity> findByUsername(String username);
}

