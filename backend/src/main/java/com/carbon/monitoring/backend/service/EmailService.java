package com.carbon.monitoring.backend.service;

import com.carbon.monitoring.backend.entity.User;
import com.carbon.monitoring.backend.entity.VerifyCode;

public interface EmailService {
    void sendEmail(String toEmail,String subject,String text);

    VerifyCode sendVerifyCode(String toEmail);
}
