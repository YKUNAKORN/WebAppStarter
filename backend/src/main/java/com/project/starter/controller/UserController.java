package com.project.starter.controller;

import com.project.starter.dto.UpdateProfileRequest;
import com.project.starter.dto.UserProfileResponse;
import com.project.starter.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

// Controller for User endpoints (login required)
@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    // GET /api/users/profile - Get profile of logged-in user
    @GetMapping("/profile")
    public ResponseEntity<UserProfileResponse> getProfile(Authentication authentication) {
        // Extract email from authentication object
        String email = authentication.getName();
        UserProfileResponse profile = userService.getProfile(email);
        return ResponseEntity.ok(profile);
    }
    
    // PUT /api/users/profile - Update profile
    @PutMapping("/profile")
    public ResponseEntity<UserProfileResponse> updateProfile(
            @Valid @RequestBody UpdateProfileRequest request,
            Authentication authentication) {
        
        String email = authentication.getName();
        UserProfileResponse updatedProfile = userService.updateProfile(email, request);
        return ResponseEntity.ok(updatedProfile);
    }
}
