package com.sk.app.shopiobackendapp.otp.service.impl;

public interface EmailOtpServiceContract {
    String generateOtp(String email);
    void verifyOtp(String email, String otp);
}
