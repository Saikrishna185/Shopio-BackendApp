package com.sk.app.shopiobackendapp.users.dto;

import lombok.Data;

@Data
public class OtpVerificationRequest {
    String otp;
    String email;
}
