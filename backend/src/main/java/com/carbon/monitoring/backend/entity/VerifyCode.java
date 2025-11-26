package com.carbon.monitoring.backend.entity;

import java.time.LocalDateTime;

/*
* 存放验证码信息用于注册
* */
public class VerifyCode {
    private String email;
    private String code;
    private LocalDateTime created_at;

    public VerifyCode(String email, String code, LocalDateTime created_at) {
        this.email = email;
        this.code = code;
        this.created_at = created_at;
    }
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }
}
