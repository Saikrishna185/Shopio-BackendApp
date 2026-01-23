package com.sk.app.shopiobackendapp.auth.service;

import com.sk.app.shopiobackendapp.auth.service.impl.AuthServiceContract;
import com.sk.app.shopiobackendapp.security.jwt.entity.JWTToken;
import com.sk.app.shopiobackendapp.security.jwt.repository.JWTTokenRepository;
import com.sk.app.shopiobackendapp.users.entity.Users;
import com.sk.app.shopiobackendapp.users.repository.UserRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Optional;

@Service
public class AuthService implements AuthServiceContract {
    
    
    private final Key SIGNING_KEY;
    private final UserRepository userRepository;
    private final JWTTokenRepository jwtTokenRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    
    public AuthService(@Value("${jwt.secret}") String jwtSecret, UserRepository userRepository, JWTTokenRepository jwtTokenRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtTokenRepository = jwtTokenRepository;
        this.passwordEncoder = passwordEncoder;
        if(jwtSecret.getBytes(StandardCharsets.UTF_8).length < 64) {
            throw new IllegalArgumentException("jwtSecret length less than 64");
        }
        this.SIGNING_KEY = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }
    
    @Override
    public Users authenticate(String username, String password) {
        Users users = userRepository
                .findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("Invalid username or password")
                );
        if(!passwordEncoder.matches(password, users.getPassword())) {
            throw new RuntimeException("Invalid username or password");
        }
        
        if(!users.isEmailVerified()) {
            throw new RuntimeException("Please verify your email before logging in");
        }
        return users;
    }
    
    @Override
    public String generateToken(Users users) {
        String token;
        LocalDateTime now = LocalDateTime.now();
        
        Optional<JWTToken> existingTokenOpt = jwtTokenRepository.findByUser_UserId(users.getUserId());
        if(existingTokenOpt.isPresent() && now.isBefore(existingTokenOpt.get().getExpiresAt())) {
            token = existingTokenOpt.get().getToken();
        } else {
            token = generateNewToken(users);
            existingTokenOpt.ifPresent(jwtTokenRepository::delete);
            saveToken(users, token);
        }
        return token;
    }
    
    @Override
    public String generateNewToken(Users users) {
        Instant now = Instant.now();
        return Jwts.builder()
                .subject(users.getUsername())
                .claim("role", users.getRole().name())
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plus(1, ChronoUnit.HOURS)))
                .signWith(SIGNING_KEY)
                .compact();
    }
    
    @Override
    public void saveToken(Users users, String token) {
        JWTToken jwtToken = new JWTToken(users, token, LocalDateTime.now().plusHours(1));
        jwtTokenRepository.save(jwtToken);
    }
}
