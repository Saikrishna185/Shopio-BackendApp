package com.sk.app.shopiobackendapp.otp.repository;

import com.sk.app.shopiobackendapp.otp.entity.EmailOtp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmailOtpRepository extends JpaRepository<EmailOtp,Long> {
    Optional<EmailOtp> findTopByEmailOrderByCreatedAtDesc(String email);
}
