package com.project.starter.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// DTO for receiving Registration data
public class RegisterRequest {
    
    @NotBlank(message = "Email จำเป็นต้องกรอก")
    @Email(message = "รูปแบบ Email ไม่ถูกต้อง")
    private String email;
    
    @NotBlank(message = "Password จำเป็นต้องกรอก")
    @Size(min = 6, message = "Password ต้องมีอย่างน้อย 6 ตัวอักษร")
    private String password;
    
    @NotBlank(message = "ชื่อ-นามสกุล จำเป็นต้องกรอก")
    private String fullName;
    
    // Constructors
    public RegisterRequest() {
    }
    
    public RegisterRequest(String email, String password, String fullName) {
        this.email = email;
        this.password = password;
        this.fullName = fullName;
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
    
    public String getFullName() {
        return fullName;
    }
    
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
}
