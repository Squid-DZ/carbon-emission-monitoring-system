package com.carbon.monitoring.backend.service.impl;

import com.carbon.monitoring.backend.entity.Company;
import com.carbon.monitoring.backend.entity.User;
import com.carbon.monitoring.backend.exception.CustomException;
import com.carbon.monitoring.backend.mapper.CompanyMapper;
import com.carbon.monitoring.backend.mapper.UserMapper;
import com.carbon.monitoring.backend.service.UserService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Resource
    private UserMapper userMapper;
    @Resource
    private CompanyMapper companyMapper;

    public boolean updateAvatar(User user) {
        return userMapper.updateAvatar(user);
    }

    @Override
    public boolean updateUserImf(User user) {
        return userMapper.updateUserImf(user);
    }

    @Override
    public List<User> selectComUserList(User user) {
        return userMapper.selectComUserList(user);
    }

    @Override
    public void addComUser(User comUser) {
        Company dbcompany = companyMapper.selectByCompanyId(comUser.getCompanyId());
        if(!"COM".equals(comUser.getRole())){
            throw new CustomException("400","非法操作");
        }else if(dbcompany == null){
            throw new CustomException("400", "企业编号无效");
        }

        userMapper.insert(comUser);
    }

    @Override
    public void deletUser(Integer userId) {
        userMapper.deleteById(userId);
    }

    @Override
    public User selectUserById(Integer id) {
        return userMapper.selectByUserId(id);
    }

    public PageInfo<User> selectComUserPage(User user, Integer pageNum, Integer pageSize) {
//        PageHelper.startPage(pageNum,pageSize);
//        List<User> list = userMapper.selectAll();
//        return PageInfo.of(list);
        try {
            // 设置分页参数
            PageHelper.startPage(pageNum, pageSize);
            // 执行查询
            List<User> list = userMapper.selectComUserList(user);
            // 封装分页信息
            return new PageInfo<>(list);
        } finally {
            // 清除 PageHelper 的线程局部变量
            PageHelper.clearPage();
        }
    }
}
