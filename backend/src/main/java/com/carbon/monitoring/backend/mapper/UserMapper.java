package com.carbon.monitoring.backend.mapper;

import com.carbon.monitoring.backend.entity.User;
import org.apache.ibatis.annotations.Delete;

import java.util.List;

public interface UserMapper {
    List<User> selectAll();
    User selectByUserId(Integer UserId);
    User selectByNameAndEmail(String userName, String email);

    String selectEmailByCompanyId(String companyId);
    List<User> selectComUserList(User user);
    void insert(User user);
    boolean updateAvatar(User user);
    boolean updateUserImf(User user);
    @Delete("delete from `user` where user_id = #{userId}")
    void deleteById(Integer userId);
}
