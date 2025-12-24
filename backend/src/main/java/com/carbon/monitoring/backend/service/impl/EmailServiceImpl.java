package com.carbon.monitoring.backend.service.impl;

import com.carbon.monitoring.backend.entity.Email;
import com.carbon.monitoring.backend.entity.User;
import com.carbon.monitoring.backend.entity.VerifyCode;
import com.carbon.monitoring.backend.mapper.VerifyCodeMapper;
import com.carbon.monitoring.backend.service.EmailService;
import jakarta.annotation.Resource;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Date;

@Service
public class EmailServiceImpl implements EmailService {

    @Value("${spring.mail.username}")
    private String emailSender;
    @Resource
    private JavaMailSender javaMailSender;
    @Resource
    private VerifyCodeMapper verifyCodeMapper;

    @Override
    public void sendEmail(Email email) {
        // 创建邮件对象实例
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        try {
            MimeMessageHelper messageHelper = new MimeMessageHelper(mimeMessage, true);
            // 设置主题
            messageHelper.setSubject(email.getSubject());
            // 设置邮件发送者
            messageHelper.setFrom(emailSender);
            // 设置邮件接收者
            messageHelper.setTo(email.getToEmail());
            // 设置邮件发送日期
            messageHelper.setSentDate(new Date());
            // 设置邮件正文
            messageHelper.setText(email.getText(), true);

        } catch (MessagingException e) {
            e.printStackTrace();
        }
        // 邮件发送
        javaMailSender.send(mimeMessage);
    }

    @Override
    public VerifyCode sendVerifyCode(String toEmail) {
        // 生成一个六位数的验证码,发送到指定邮箱
        SecureRandom secureRandom = new SecureRandom();
        int code = secureRandom.nextInt(900000) + 100000; // 最小值是100000，最大值是999999
        String verCode = String.valueOf(code);
        String subject = "【CEMS】邮箱验证码";
        String text = "【CEMS】验证码:"+verCode+", 有效期五分钟，请勿泄露给他人，如非本人操作，请忽略此信息。";
        Email email = new Email(toEmail,subject,text);
        sendEmail(email);

        // 将验证码写入数据库
        VerifyCode verifyCode = new VerifyCode(toEmail,verCode,LocalDateTime.now());
        if (verifyCodeMapper.selectByEmail(toEmail) == null){
            verifyCodeMapper.insert(verifyCode);
        } else {
            verifyCodeMapper.updateByEmail(verifyCode);
        }
        return verifyCode;
    }
}
