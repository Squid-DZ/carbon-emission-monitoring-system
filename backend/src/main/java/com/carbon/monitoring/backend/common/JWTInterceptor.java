package com.carbon.monitoring.backend.common;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.carbon.monitoring.backend.entity.User;
import com.carbon.monitoring.backend.exception.CustomException;
import com.carbon.monitoring.backend.service.AuthService;
import com.carbon.monitoring.backend.service.UserService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class JWTInterceptor implements HandlerInterceptor {

    @Resource
    AuthService authService;
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 放行OPTIONS请求
        if (HttpMethod.OPTIONS.toString().equals(request.getMethod())) {
            return true;
        }

        //1、从请求头拿到token
        String token = request.getHeader("token");
        if(ObjectUtil.isEmpty(token)){
            //请求头没有则尝试从参数中拿token
            token = request.getParameter("token");
        }

        //2、开始执行认证token
        if(StrUtil.isBlank(token)){
            //没拿到token则抛出错误
            throw new CustomException("401","您没有操作权限");
        }
        User dbUser;
        try {
            //拿到payload
            String audience = JWT.decode(token).getAudience().get(0);
            String[] split = audience.split("-");
            String userId = split[0];
            String role = split[1];
            dbUser = authService.roleVerify(Integer.valueOf(userId),role);
        }catch (Exception e){
            throw new CustomException("401","您无权访问");
        }
        if (dbUser == null){
            throw new CustomException("401","您无权访问");
        }

        //3、验证签名
        try{
            JWTVerifier jwtVerifier = JWT.require(Algorithm.HMAC256(dbUser.getPassword())).build();
            jwtVerifier.verify(token);
        }catch (Exception e){
            throw new CustomException("401","您无权访问");
        }
        return true;
    }
}
