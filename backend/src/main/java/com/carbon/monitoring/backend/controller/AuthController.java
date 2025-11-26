package com.carbon.monitoring.backend.controller;

import com.carbon.monitoring.backend.common.Result;
import com.carbon.monitoring.backend.entity.User;
import com.carbon.monitoring.backend.service.AuthService;
import com.carbon.monitoring.backend.service.EmailService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Resource
    private AuthService authService;

    @Resource
    private EmailService emailService;

    @PostMapping("/login")
    public Result login(@RequestBody User user) {
        return Result.success(authService.login(user));
    }

    @PostMapping("/sendVerifyCode")
    public Result sendVerifyCode(@RequestParam String email){
        if (emailService.sendVerifyCode(email) != null)
            return Result.success();
        else
            return null;
    }
    @PostMapping("/register")
    public Result register(@RequestBody User user,@RequestParam String code){
        return Result.success(authService.register(user,code));
    }
}
