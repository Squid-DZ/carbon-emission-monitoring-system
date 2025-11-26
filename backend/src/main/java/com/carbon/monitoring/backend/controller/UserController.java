package com.carbon.monitoring.backend.controller;

import com.carbon.monitoring.backend.common.Result;
import com.carbon.monitoring.backend.entity.User;
import com.carbon.monitoring.backend.service.UserService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    private UserService userService;

    @PostMapping("/addComUser")
    public Result addComUser(@RequestBody User comUser) {
        userService.addComUser(comUser);
        return Result.success();
    }
    @DeleteMapping("/deleteUser")
    public Result deleteUser(@RequestParam Integer userId){
        userService.deletUser(userId);
        return Result.success();
    }
    @PutMapping("/updateAvatar")
    public Result updateAvatar(@RequestBody User user) {
        if(userService.updateAvatar(user))
            return Result.success();
        return Result.error();
    }

    @PutMapping("/updateUserImf")
    public Result updateUserImf(@RequestBody User user) {
        if(userService.updateUserImf(user))
            return Result.success();
        return Result.error();
    }

    @PostMapping("/selectById")
    public Result selectById(@RequestParam Integer id){
        return Result.success(userService.selectUserById(id));
    }

    @GetMapping("/selectComUserList")
    public Result selectComUserList(@RequestBody User user){
        return Result.success(userService.selectComUserList(user));
    }
    @PostMapping("/selectComUserPage")
    public Result selectComUserPage(@RequestBody User user,
                                    @RequestParam(defaultValue = "1") Integer pageNum,
                                    @RequestParam(defaultValue = "5") Integer pageSize){
        PageInfo<User> list = userService.selectComUserPage(user,pageNum,pageSize);
        return Result.success(list);
    }
}
