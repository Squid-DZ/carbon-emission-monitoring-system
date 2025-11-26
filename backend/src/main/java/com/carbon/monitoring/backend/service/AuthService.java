package com.carbon.monitoring.backend.service;

import com.carbon.monitoring.backend.entity.User;

//功能范围：处理认证（登录/注册/登出/Token 等）
public interface AuthService {

    User login(User user);
    User register(User user, String code);
    User roleVerify(Integer id, String role);

}
