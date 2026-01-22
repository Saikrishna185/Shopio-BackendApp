package com.sk.app.shopiobackendapp.notification;

import com.sk.app.shopiobackendapp.notification.impl.EmailNotificationServiceContract;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailNotificationService implements EmailNotificationServiceContract {
    private final JavaMailSender mailSender;
    
    @Override
    public void sendOtpEmail(String email, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("sksahu2083@gmail.com");
        message.setTo(email);
        message.setSubject("Verify your email");
        message.setText(
                "Email Verification\n\n" +
                        "Your OTP is: " + otp + "\n\n" +
                        "This OTP is valid for 5 minutes."
        );
        mailSender.send(message);
    }
}
