package com.project.starter.dto;

import jakarta.validation.constraints.NotBlank;

// DTO for receiving Profile update data
public class UpdateProfileRequest {
    
    @NotBlank(message = "ชื่อ-นามสกุล จำเป็นต้องกรอก")
    private String fullName;
    
    // Constructors
    public UpdateProfileRequest() {
    }
    
    public UpdateProfileRequest(String fullName) {
        this.fullName = fullName;
    }
    
    // Getters and Setters
    public String getFullName() {
        return fullName;
    }
    
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
}
