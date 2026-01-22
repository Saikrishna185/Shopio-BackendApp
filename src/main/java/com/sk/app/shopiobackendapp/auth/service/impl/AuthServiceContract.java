package com.sk.app.shopiobackendapp.auth.service.impl;

import com.sk.app.shopiobackendapp.security.jwt.entity.JWTToken;
import com.sk.app.shopiobackendapp.users.entity.Users;

public interface AuthServiceContract {
    Users authenticate(String username, String password);
    String generateToken(Users users);
    String generateNewToken(Users users);
    void saveToken(Users users, String token);
}
