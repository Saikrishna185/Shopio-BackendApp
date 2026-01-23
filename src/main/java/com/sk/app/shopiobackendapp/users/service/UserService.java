package com.sk.app.shopiobackendapp.users.service;

import com.sk.app.shopiobackendapp.notification.EmailNotificationService;
import com.sk.app.shopiobackendapp.otp.service.EmailOtpService;
import com.sk.app.shopiobackendapp.users.entity.Role;
import com.sk.app.shopiobackendapp.users.entity.Users;
import com.sk.app.shopiobackendapp.users.repository.UserRepository;
import com.sk.app.shopiobackendapp.users.service.impl.UserServiceContract;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService implements UserServiceContract {
    
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final EmailOtpService emailOtpService;
    private final EmailNotificationService emailNotificationService;
    
    @Override
    public Users registerUser(Users user, String adminAccess) {
        if(userRepository.findByUsername(user.getUsername()).isPresent()){
            throw new RuntimeException("Username is already in use");
        }
        if(userRepository.findByEmail(user.getEmail()).isPresent()){
            throw new RuntimeException("Email is already in use");
        }
        
        if ("SHOPIO_ADMIN_2026".equals(adminAccess)) {
            user.setRole(Role.ADMIN);
        } else {
            user.setRole(Role.CUSTOMER);
        }
        
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setEmailVerified(false);
        
        Users savedUser = userRepository.save(user);
        String otp = emailOtpService.generateOtp(savedUser.getEmail());
        emailNotificationService.sendOtpEmail(savedUser.getEmail(), otp);
        return savedUser;
    }
    
    @Override
    public void verifyUserEmail(String email, String otp) {
        emailOtpService.verifyOtp(email, otp);
        
        Users users = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        users.setEmailVerified(true);
        userRepository.save(users);
    }
    
    @Override
    public void resendOtp(String email) {
        
        Users user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (user.isEmailVerified()) {
            throw new RuntimeException("Email already verified");
        }
        
        String otp = emailOtpService.generateOtp(email);
        emailNotificationService.sendOtpEmail(email, otp);
    }
    
}
