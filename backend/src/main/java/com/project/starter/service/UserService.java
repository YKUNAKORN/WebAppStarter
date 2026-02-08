package com.project.starter.service;

import com.project.starter.dto.UpdateProfileRequest;
import com.project.starter.dto.UserProfileResponse;
import com.project.starter.entity.User;
import com.project.starter.exception.ResourceNotFoundException;
import com.project.starter.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// Service for managing User
@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    // Get User by email
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
    
    // Convert User entity to UserProfileResponse
    public UserProfileResponse convertToProfileResponse(User user) {
        return new UserProfileResponse(
                user.getId(),
                user.getEmail(),
                user.getFullName(),
                user.getRole(),
                user.getIsActive(),
                user.getCreatedAt()
        );
    }
    
    // Update Profile
    public UserProfileResponse updateProfile(String email, UpdateProfileRequest request) {
        User user = getUserByEmail(email);
        user.setFullName(request.getFullName());
        User updatedUser = userRepository.save(user);
        
        return convertToProfileResponse(updatedUser);
    }
    
    // Get Profile
    public UserProfileResponse getProfile(String email) {
        User user = getUserByEmail(email);
        return convertToProfileResponse(user);
    }
}
