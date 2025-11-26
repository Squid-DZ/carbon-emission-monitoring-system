package com.carbon.monitoring.backend.service;

import com.carbon.monitoring.backend.entity.User;
import com.github.pagehelper.PageInfo;

import java.util.List;

//功能范围：用户管理
public interface UserService {
    void addComUser(User comUser);
    void deletUser(Integer userId);
    User selectUserById(Integer id);
    boolean updateAvatar(User user);
    boolean updateUserImf(User user);
    List<User> selectComUserList(User user);
    PageInfo<User> selectComUserPage(User user, Integer pageNum, Integer pageSize);
}
