package com.sk.app.shopiobackendapp.auth.dto;

import lombok.Data;

@Data
public class LoginRequest {
    String username;
    String password;
}
