package com.project.starter.service;

import org.springframework.stereotype.Service;

// Service for sending Email (simple example - display in console only)
@Service
public class EmailService {
    
    // Send email for password reset
    public void sendPasswordResetEmail(String email, String resetLink) {
        // In production, should use JavaMailSender or third-party service like SendGrid
        // For now, we just display in console as an example
        
        System.out.println("=================================");
        System.out.println("ส่ง Email ถึง: " + email);
        System.out.println("หัวข้อ: รีเซ็ตรหัสผ่าน");
        System.out.println("ลิงก์สำหรับรีเซ็ตรหัสผ่าน: " + resetLink);
        System.out.println("=================================");
    }
    
    // Send welcome email to new member
    public void sendWelcomeEmail(String email, String fullName) {
        System.out.println("=================================");
        System.out.println("ส่ง Email ถึง: " + email);
        System.out.println("หัวข้อ: ยินดีต้อนรับ");
        System.out.println("เนื้อหา: สวัสดี " + fullName + " ยินดีต้อนรับสู่ระบบของเรา!");
        System.out.println("=================================");
    }
}
