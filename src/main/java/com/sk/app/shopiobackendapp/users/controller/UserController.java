package com.sk.app.shopiobackendapp.users.controller;

import com.sk.app.shopiobackendapp.users.dto.OtpVerificationRequest;
import com.sk.app.shopiobackendapp.users.dto.UsersDTO;
import com.sk.app.shopiobackendapp.users.entity.Users;
import com.sk.app.shopiobackendapp.users.service.impl.UserServiceContract;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserServiceContract userService;
    
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(
            @RequestBody UsersDTO userDTO,
            @RequestHeader(value = "X-ADMIN-SECRET", required = false) String adminSecret
            ){
        Users user = new Users();
        user.setUsername(userDTO.getUsername());
        user.setEmail(userDTO.getEmail());
        user.setPassword(userDTO.getPassword());
        try {
            Users registeredUser = userService.registerUser(user, adminSecret);
            return ResponseEntity.ok(
                    Map.of(
                            "message","User registered successfully!",
                            user, registeredUser
                    )
            );
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(
                    Map.of("message",e.getMessage())
            );
        }
    }
    
    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@RequestBody OtpVerificationRequest request){
        try {
            userService.verifyUserEmail(request.getEmail(), request.getOtp());
            return ResponseEntity.ok(
                    Map.of("message", "Email verified successfully. You can now login.")
            );
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(
                    Map.of("message",e.getMessage())
            );
        }
    }
    
    @PostMapping("/resend-otp")
    public ResponseEntity<?> resendOtp(@RequestBody Map<String, String> request) {
        userService.resendOtp(request.get("email"));
        return ResponseEntity.ok(Map.of("message", "OTP resent successfully"));
    }
    
}
