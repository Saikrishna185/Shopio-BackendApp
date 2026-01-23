package com.sk.app.shopiobackendapp.otp.service;

import com.sk.app.shopiobackendapp.otp.entity.EmailOtp;
import com.sk.app.shopiobackendapp.otp.repository.EmailOtpRepository;
import com.sk.app.shopiobackendapp.otp.service.impl.EmailOtpServiceContract;
import com.sk.app.shopiobackendapp.users.entity.Users;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class EmailOtpService implements EmailOtpServiceContract {
    private final EmailOtpRepository  emailOtpRepository;
    @Override
    public String generateOtp(String email) {
        Optional<EmailOtp> existingOtpOpt = emailOtpRepository.findTopByEmailOrderByCreatedAtDesc(email);
        if (existingOtpOpt.isPresent()) {
            EmailOtp existingOtp = existingOtpOpt.get();
            
            if(existingOtp.getLastSentAt().isAfter(LocalDateTime.now().minusMinutes(2))){
                throw new RuntimeException("Please wait 2 minutes before requesting otp again");
            }
            
            existingOtp.setUsed(true);
            emailOtpRepository.save(existingOtp);
        }
        String otp = String.format("%06d", new Random().nextInt(999999));
        EmailOtp emailOtp = new EmailOtp(email, otp, LocalDateTime.now().plusMinutes(5));
        emailOtpRepository.save(emailOtp);
        return otp;
    }
    
    @Override
    public void verifyOtp(String email, String otp) {
        EmailOtp latestOtp = emailOtpRepository
                .findTopByEmailOrderByCreatedAtDesc(email)
                .orElseThrow(() -> new RuntimeException("Otp Not Found"));
        
        if(latestOtp.isUsed()){
            throw new RuntimeException("Otp Already Used");
        }
        if(latestOtp.getExpiresAt().isBefore(LocalDateTime.now())){
            throw new RuntimeException("Otp Expired");
        }
        if (latestOtp.getAttemptCount() >= 4) {
            throw new RuntimeException("Maximum OTP attempts exceeded. Please resend OTP.");
        }
        if(!latestOtp.getOtp().equals(otp)){
            latestOtp.setAttemptCount(latestOtp.getAttemptCount() + 1);
            emailOtpRepository.save(latestOtp);
            throw new RuntimeException("Invalid Otp");
        }
        
        latestOtp.setUsed(true);
        emailOtpRepository.save(latestOtp);
    }
    
}
