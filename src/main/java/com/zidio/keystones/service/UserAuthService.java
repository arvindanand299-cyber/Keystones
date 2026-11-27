package com.zidio.keystones.service;

import com.zidio.keystones.dto.*;
import com.zidio.keystones.entity.UserAuth;
import com.zidio.keystones.repository.UserAuthRepo;
import com.zidio.keystones.security.JWTTokenUtil;
import com.zidio.keystones.security.TokenKillService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserAuthService {

    private final UserAuthRepo repo;
    private final PasswordEncoder passwordEncoder;
    private final JWTTokenUtil jwtUtil;
    private final EmailService emailService;
    private final TokenKillService tokenKillService;

    public AuthResponseDTO register(RegisterRequestDTO register) {

        Optional<UserAuth> existingUser =
                repo.findByEmail(register.getEmail());

        if (existingUser.isPresent()) {
            throw new RuntimeException("User already exist");
        }

        UserAuth user = new UserAuth();

        user.setFirstName(register.getFirstName());
        user.setLastName(register.getLastName());
        user.setEmail(register.getEmail());
        user.setPassword(
                passwordEncoder.encode(register.getPassword())
        );
        user.setPhone(register.getPhone());
        user.setRole(register.getRole());

        repo.save(user);

        String token = jwtUtil.generateToken(user);

        return new AuthResponseDTO(
                token,
                "User register successfully"
        );
    }

    public String login(LoginRequestDTO login) {

        UserAuth user = repo.findByEmail(login.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(login.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return jwtUtil.generateToken(user);
    }

    public void forgotPassword(ForgotPasswordDTO forgotPassword) {

        UserAuth user = repo.findByEmail(forgotPassword.getEmail())
                .orElseThrow(() -> new RuntimeException("User Not Exist"));

        String token = UUID.randomUUID().toString();

        user.setResetToken(token);
        user.setResetTokenExpiry(
                new Date(System.currentTimeMillis() + (1000 * 60 * 10))
        );

        repo.save(user);

        System.out.println("Reset Password token : " + token);

        String resetLink =
                "http://localhost:8080/auth/users/reset-password?token=" + token;

        emailService.sendResetPasswordLink(user.getEmail(), resetLink);
    }

    public void resetPassword(ResetPasswordDTO resetPassword) {

        UserAuth user = repo.findByResetToken(resetPassword.getToken())
                .orElseThrow(() -> new RuntimeException("Invalid Token"));

        if (user.getResetTokenExpiry().before(new Date())) {
            throw new RuntimeException("Reset Password link expired");
        }

        user.setPassword(
                passwordEncoder.encode(resetPassword.getNewPassword())
        );

        user.setResetToken(null);
        user.setResetTokenExpiry(null);

        repo.save(user);
    }

    // NEW METHOD: Logout / Kill Token
    public String logout(String authHeader) {

        String token = jwtUtil.exractToken(authHeader);

        if (token == null || token.isBlank()) {
            throw new RuntimeException("Authorization token is missing");
        }

        if (!jwtUtil.validateToken(token)) {
            throw new RuntimeException("Invalid or expired token");
        }

        if (tokenKillService.isBlockedToken(token)) {
            return "Token already revoked";
        }

        tokenKillService.blackListToken(token);

        return "Logout successful. Token has been revoked.";
    }
}