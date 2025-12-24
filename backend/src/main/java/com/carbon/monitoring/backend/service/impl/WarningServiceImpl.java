package com.carbon.monitoring.backend.service.impl;

import com.carbon.monitoring.backend.entity.Email;
import com.carbon.monitoring.backend.exception.CustomException;
import com.carbon.monitoring.backend.mapper.UserMapper;
import com.carbon.monitoring.backend.service.EmailService;
import com.carbon.monitoring.backend.service.WarningService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class WarningServiceImpl implements WarningService {
    @Resource
    private UserMapper userMapper;
    @Resource
    private EmailService emailService;
    @Override
    public void sendWarningEmail(Email email) {
        System.out.println("3333333333333333333333333333333"+email.getSubject());
        String companyId = email.getCompanyId();
        String companyEmail = userMapper.selectEmailByCompanyId(companyId);
        if(companyEmail != null && !companyEmail.isEmpty()){
            email.setToEmail(companyEmail);
            emailService.sendEmail(email);
        }else{
            throw new CustomException("404","企业或企业邮箱不存在");
        }
    }
}
