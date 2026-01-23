package com.sk.app.shopiobackendapp.users.service.impl;

import com.sk.app.shopiobackendapp.users.entity.Users;

public interface UserServiceContract {
    Users registerUser(Users user,  String adminAccess);
    void verifyUserEmail(String email, String otp);
    void resendOtp(String email);
}
