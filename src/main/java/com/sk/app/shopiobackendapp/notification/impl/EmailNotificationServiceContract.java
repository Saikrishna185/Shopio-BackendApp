package com.sk.app.shopiobackendapp.notification.impl;

public interface EmailNotificationServiceContract {
    void sendOtpEmail(String email, String otp);
}
