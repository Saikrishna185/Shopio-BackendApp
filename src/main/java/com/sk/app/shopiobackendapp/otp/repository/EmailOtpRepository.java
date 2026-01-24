package com.sk.app.shopiobackendapp.otp.repository;

import com.sk.app.shopiobackendapp.otp.entity.EmailOtp;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface EmailOtpRepository extends JpaRepository<EmailOtp,Long> {
    Optional<EmailOtp> findTopByEmailOrderByCreatedAtDesc(String email);
    @Modifying
    @Transactional
    @Query("""
    DELETE FROM EmailOtp o
    WHERE o.expiresAt < :now
       OR o.used = true
""")
    void deleteExpiredOrUsedOtps(LocalDateTime now);
}
