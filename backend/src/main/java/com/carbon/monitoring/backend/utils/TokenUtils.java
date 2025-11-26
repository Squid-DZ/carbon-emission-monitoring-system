package com.carbon.monitoring.backend.utils;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.carbon.monitoring.backend.entity.User;
import com.carbon.monitoring.backend.service.AuthService;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.scheduling.quartz.ResourceLoaderClassLoadHelper;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Date;

@Component
public class TokenUtils {
    @Resource
    AuthService authService;
    static AuthService staticAuthService;

    // springboot 工程启动时运行
    @PostConstruct
    public void init() {
        staticAuthService = authService;
    }

    /*
    *  生成token
    * */
    public static String createToken(String data, String sign){
        return JWT.create().withAudience(data)  //将userId-role保存到token的payload载荷里
                .withExpiresAt(DateUtil.offsetDay(new Date(), 1)) //1天后token过期
                .sign(Algorithm.HMAC256(sign));  //将password作为token的秘钥，HMAC256算法加密
    }

    /*
    * 获取当前登录用户信息（通过token）
    * */
    public static User getCurrentUser() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String token = request.getHeader("token");
        if (StrUtil.isBlank(token)){
            token = request.getParameter("token");
        }
        User dbUser;
        //拿到payload
        String audience = JWT.decode(token).getAudience().get(0);
        String[] split = audience.split("-");
        String userId = split[0];
        String role = split[1];
        dbUser = staticAuthService.roleVerify(Integer.valueOf(userId),role); //验证失败返回null
        return dbUser;
    }
}
