package com.project.starter.service;

import com.project.starter.dto.AuthResponse;
import com.project.starter.dto.ForgotPasswordRequest;
import com.project.starter.dto.LoginRequest;
import com.project.starter.dto.RegisterRequest;
import com.project.starter.dto.ResetPasswordRequest;
import com.project.starter.entity.User;
import com.project.starter.repository.UserRepository;
import com.project.starter.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

// Service for managing Authentication
@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtTokenProvider jwtTokenProvider;
    
    @Autowired
    private EmailService emailService;
    
    // Register new user
    public AuthResponse register(RegisterRequest request) {
        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("This email is already in use");
        }
        
        // Create new User
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword())); // Encode password
        user.setFullName(request.getFullName());
        user.setRole("USER"); // Default role
        user.setIsActive(true); // Active by default
        
        // Save to database
        User savedUser = userRepository.save(user);
        
        // Send welcome email
        emailService.sendWelcomeEmail(savedUser.getEmail(), savedUser.getFullName());
        
        // Generate JWT token
        String token = jwtTokenProvider.generateToken(savedUser.getEmail());
        
        return new AuthResponse(token, savedUser.getEmail(), savedUser.getFullName(), savedUser.getRole());
    }
    
    // Login
    public AuthResponse login(LoginRequest request) {
        // Find User by email
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));
        
        // Check if account is active
        if (!user.getIsActive()) {
            throw new IllegalArgumentException("Account is deactivated");
        }
        
        // Check password
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }
        
        // Generate JWT token
        String token = jwtTokenProvider.generateToken(user.getEmail());
        
        return new AuthResponse(token, user.getEmail(), user.getFullName(), user.getRole());
    }
    
    // Forgot password (simple version)
    public String forgotPassword(ForgotPasswordRequest request) {
        // Check if user exists
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Email not found in system"));
        
        // Generate reset token (simple UUID)
        String resetToken = java.util.UUID.randomUUID().toString();
        
        // Set token and expiry (1 hour from now)
        user.setResetPasswordToken(resetToken);
        user.setResetPasswordExpiry(java.time.LocalDateTime.now().plusHours(1));
        userRepository.save(user);
        
        // Send reset link with token
        String resetLink = "http://localhost:3000/reset-password?token=" + resetToken;
        emailService.sendPasswordResetEmail(user.getEmail(), resetLink);
        
        return "Password reset link has been sent to " + user.getEmail();
    }
    
    // Reset password with token
    public String resetPassword(ResetPasswordRequest request) {
        // Find user by reset token
        User user = userRepository.findAll().stream()
                .filter(u -> request.getToken().equals(u.getResetPasswordToken()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Invalid or expired reset token"));
        
        // Check if token is expired
        if (user.getResetPasswordExpiry() == null || user.getResetPasswordExpiry().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Reset token has expired");
        }
        
        // Update password
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        
        // Clear reset token
        user.setResetPasswordToken(null);
        user.setResetPasswordExpiry(null);
        
        userRepository.save(user);
        
        return "Password has been reset successfully";
    }
}
