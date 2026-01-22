package com.sk.app.shopiobackendapp.security.jwt.entity;

import com.sk.app.shopiobackendapp.users.entity.Users;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "jwt_tokens")
public class JWTToken {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "token_id")
    private Integer tokenId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private Users user;
    
    @Column(nullable = false, length = 500)
    private String token;
    
    @Column(name = "expires_at", nullable = false)
    private LocalDateTime expiresAt;
    
    public JWTToken(Users users, String token, LocalDateTime localDateTime) {
        this.user = users;
        this.token = token;
        this.expiresAt = localDateTime;
    }
    
    public JWTToken() {
    
    }
}