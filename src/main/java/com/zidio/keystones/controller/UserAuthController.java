package com.zidio.keystones.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.zidio.keystones.dto.AuthResponseDTO;
import com.zidio.keystones.dto.ForgotPasswordDTO;
import com.zidio.keystones.dto.LoginRequestDTO;
import com.zidio.keystones.dto.RegisterRequestDTO;
import com.zidio.keystones.dto.ResetPasswordDTO;
import com.zidio.keystones.service.UserAuthService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/user_auth")
@RequiredArgsConstructor
public class UserAuthController {

    @Autowired
    private UserAuthService userService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDTO> register(
            @RequestBody RegisterRequestDTO register) {

        return ResponseEntity.ok(userService.register(register));
    }

  @PostMapping("/login")
public ResponseEntity<String> login(
        @RequestBody LoginRequestDTO login) {

    String token = userService.login(login);
    return ResponseEntity.ok(token);
}

    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(
            @RequestBody ForgotPasswordDTO forgotPassword) {

        userService.forgotPassword(forgotPassword);

        return ResponseEntity.ok(
                "Reset password link has been sent to your registered email");
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(
            @RequestBody ResetPasswordDTO resetPassword) {

        userService.resetPassword(resetPassword);

        return ResponseEntity.ok("Password reset successful");
    }

 @PostMapping("/logout")
public ResponseEntity<String> logout(HttpServletRequest request) {

    String authHeader = request.getHeader("Authorization");

    return ResponseEntity.ok(userService.logout(authHeader));
}
}