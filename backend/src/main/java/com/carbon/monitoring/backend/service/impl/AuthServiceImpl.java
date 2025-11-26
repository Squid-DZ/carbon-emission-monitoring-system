package com.carbon.monitoring.backend.service.impl;

import com.carbon.monitoring.backend.entity.User;
import com.carbon.monitoring.backend.entity.VerifyCode;
import com.carbon.monitoring.backend.mapper.CompanyMapper;
import com.carbon.monitoring.backend.mapper.RegulatorMapper;
import com.carbon.monitoring.backend.mapper.UserMapper;
import com.carbon.monitoring.backend.mapper.VerifyCodeMapper;
import com.carbon.monitoring.backend.service.AuthService;
import com.carbon.monitoring.backend.exception.CustomException;
import com.carbon.monitoring.backend.utils.TokenUtils;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthServiceImpl implements AuthService {
    @Resource
    private UserMapper userMapper;
    @Resource
    private CompanyMapper companyMapper;
    @Resource
    private RegulatorMapper regulatorMapper;
    @Resource
    private VerifyCodeMapper verifyCodeMapper;

    @Override
    public User login(User user) {
        Integer userId = user.getUserId();
        String password = user.getPassword();
        if (userId == null || password == null){
            throw new CustomException("500","账号或密码为空");
        }

        User dbUser = userMapper.selectByUserId(userId);
        if (dbUser == null){
            throw new CustomException("500", "账号不存在");
        }else if (!dbUser.getPassword().equals(password)){
            throw new CustomException("500", "账号或密码错误");
        }else if (!dbUser.getRole().equals(user.getRole())){
            throw new CustomException("500", "身份验证错误");
        }
        String token = TokenUtils.createToken(dbUser.getUserId() + "-" + dbUser.getRole(), dbUser.getPassword());
        User simUser = new User();
        simUser.setUserId(dbUser.getUserId());
        simUser.setUserName(dbUser.getUserName());
        simUser.setAvatar(dbUser.getAvatar());
        simUser.setToken(token);
        return simUser;
    }

    @Override
    public User register(User user, String code) {
        if (userMapper.selectByNameAndEmail(user.getUserName(),user.getEmail()) != null){
            throw new CustomException("500", "用户已存在，请勿重复注册");
        }
        VerifyCode dbVerifyCode = verifyCodeMapper.selectByEmail(user.getEmail());
        if(dbVerifyCode == null){
            throw new CustomException("500", "请进行邮箱验证");
        }else if(!LocalDateTime.now().isBefore(dbVerifyCode.getCreated_at().plusMinutes(5))){
            throw new CustomException("500", "验证码已失效，请重新发送");
        }else if(!code.equals(dbVerifyCode.getCode())){
            throw new CustomException("500", "验证码错误，请重试");
        }
        //身份检验
        if ("REG".equals(user.getRole())){
            if (regulatorMapper.selectByRegulatorId(user.getRegulatorId()) == null){
                throw new CustomException("500", "您所在的监管部门不存在或未注册");
            }
        }else if ("COM".equals(user.getRole())){
            if (companyMapper.selectByCompanyId(user.getCompanyId()) == null){
                throw new CustomException("500", "您所在的企业不存在或未注册");
            }
        }
        userMapper.insert(user);
        User simUser = new User();
        simUser.setUserId(user.getUserId());
        return simUser;
    }

    @Override
    public User roleVerify(Integer id, String role) {
        User dbUser = userMapper.selectByUserId(id);
        if(role.equals(dbUser.getRole()))
            return dbUser;
        else
            return null;
    }

}
