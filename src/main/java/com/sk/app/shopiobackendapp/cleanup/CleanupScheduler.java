package com.sk.app.shopiobackendapp.cleanup;

import com.sk.app.shopiobackendapp.otp.repository.EmailOtpRepository;
import com.sk.app.shopiobackendapp.users.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class CleanupScheduler {
    
    private final EmailOtpRepository emailOtpRepository;
    private final UserRepository userRepository;
    
    // Runs every hour
    @Scheduled(cron = "0 0 * * * *")
    public void cleanupDatabase() {
        
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime unverifiedUserThreshold = now.minusHours(24);
        
        emailOtpRepository.deleteExpiredOrUsedOtps(now);
        userRepository.deleteUnverifiedUsers(unverifiedUserThreshold);
        
        log.info("Cleanup job executed successfully");
    }
}
