package com.sk.app.shopiobackendapp.users.dto;

import com.sk.app.shopiobackendapp.users.entity.Role;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UsersDTO {
    private String username;
    private String email;
    private String password;
    private Role role;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
