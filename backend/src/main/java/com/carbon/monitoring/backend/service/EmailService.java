package com.carbon.monitoring.backend.service;

import com.carbon.monitoring.backend.entity.Email;
import com.carbon.monitoring.backend.entity.User;
import com.carbon.monitoring.backend.entity.VerifyCode;

public interface EmailService {
    void sendEmail(Email email);

    VerifyCode sendVerifyCode(String toEmail);
}
