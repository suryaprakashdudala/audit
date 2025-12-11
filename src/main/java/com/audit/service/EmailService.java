package com.audit.service;

import org.springframework.stereotype.Service;

import com.audit.entity.User;

@Service
public interface EmailService {

    public String generateAndSendOtp(String email);

    public boolean verifyOtp(String email, String otpCode);

    public void sendUserCreationMail(User user, String password);
    
}
