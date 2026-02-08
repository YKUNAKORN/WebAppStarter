package com.project.starter.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// DTO for receiving Login data
public class LoginRequest {
    
    @NotBlank(message = "Email จำเป็นต้องกรอก")
    @Email(message = "รูปแบบ Email ไม่ถูกต้อง")
    private String email;
    
    @NotBlank(message = "Password จำเป็นต้องกรอก")
    private String password;
    
    // Constructors
    public LoginRequest() {
    }
    
    public LoginRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }
    
    // Getters and Setters
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
}
