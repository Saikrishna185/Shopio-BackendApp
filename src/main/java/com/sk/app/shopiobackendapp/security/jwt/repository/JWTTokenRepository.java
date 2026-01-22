package com.sk.app.shopiobackendapp.security.jwt.repository;

import com.sk.app.shopiobackendapp.security.jwt.entity.JWTToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JWTTokenRepository extends JpaRepository<JWTToken, Integer> {
    Optional<JWTToken> findByUser_UserId(Long userId);
}
