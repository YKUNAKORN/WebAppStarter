package com.project.starter.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// DTO for receiving Password Reset request data
public class ForgotPasswordRequest {
    
    @NotBlank(message = "Email จำเป็นต้องกรอก")
    @Email(message = "รูปแบบ Email ไม่ถูกต้อง")
    private String email;
    
    // Constructors
    public ForgotPasswordRequest() {
    }
    
    public ForgotPasswordRequest(String email) {
        this.email = email;
    }
    
    // Getters and Setters
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
}
