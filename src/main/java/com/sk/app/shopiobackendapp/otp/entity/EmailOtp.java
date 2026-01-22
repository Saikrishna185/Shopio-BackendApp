package com.sk.app.shopiobackendapp.otp.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "email_otps")
public class EmailOtp {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "otp_id")
    private Long otpId;
    
    @Column(nullable = false)
    private String email;
    
    @Column(nullable = false, length = 10)
    private String otp;
    
    @Column(name = "expires_at", nullable = false)
    private LocalDateTime expiresAt;
    
    @Column(nullable = false)
    private boolean used = false;
    
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @Column(name = "last_sent_at", nullable = false)
    private LocalDateTime lastSentAt;
    
    @Column(name = "attempt_count", nullable = false)
    private int attemptCount = 0;
    
    public EmailOtp(String email, String otp, LocalDateTime localDateTime) {
        this.email = email;
        this.otp = otp;
        this.expiresAt = localDateTime;
        this.lastSentAt = LocalDateTime.now();
    }
    
    public EmailOtp() {
    }
}