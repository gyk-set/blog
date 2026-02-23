package com.example.blogdemo.controller;

import com.example.blogdemo.common.Result;
import com.example.blogdemo.entity.User;
import com.example.blogdemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    private UserService userService;

    // 登录接口
    @PostMapping("/login")  // 完整路径: /api/user/login
    public Result login(@RequestBody User user) {
        String username = user.getUsername();
        String password = user.getPassword();

        if (username == null || username.isEmpty()) {
            return Result.error("用户名不能为空");
        }
        if (password == null || password.isEmpty()) {
            return Result.error("密码不能为空");
        }

        User loginUser = userService.login(username, password);
        if (loginUser != null) {
            loginUser.setPassword(null);
            return Result.success(loginUser);
        } else {
            return Result.error("用户名或密码错误");
        }
    }

    // 注册接口
    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        if (user.getUsername() == null || user.getUsername().isEmpty()) {
            return Result.error("用户名不能为空");
        }
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            return Result.error("密码不能为空");
        }

        boolean success = userService.register(user);
        return success ? Result.success("注册成功") : Result.error("用户名已存在");
    }

    // 验证用户是否存在（忘记密码用）
    @PostMapping("/forgot/verify")
    public Result verifyUser(@RequestBody Map<String, String> params) {
        String username = params.get("username");
        User user = userService.findByUsername(username);
        if (user != null) {
            return Result.success("用户存在");
        }
        return Result.error("用户不存在");
    }

    // 重置密码
    @PostMapping("/forgot/reset")
    public Result resetPassword(@RequestBody Map<String, String> params) {
        String username = params.get("username");
        String password = params.get("password");
        boolean success = userService.updatePassword(username, password);
        return success ? Result.success("密码重置成功") : Result.error("密码重置失败");
    }

    // 获取用户信息
    @GetMapping("/info/{id}")
    public Result getUserInfo(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user != null) {
            user.setPassword(null);
            return Result.success(user);
        }
        return Result.error("用户不存在");
    }

    // 更新用户信息
    @PostMapping("/update")
    public Result updateUser(@RequestBody User user) {
        // 不更新密码
        user.setPassword(null);
        int count = userService.updateUser(user);
        return count > 0 ? Result.success("更新成功") : Result.error("更新失败");
    }

    // 在 UserController 中添加更新头像的方法
    @PostMapping("/updateAvatar")
    public Result updateAvatar(@RequestBody Map<String, Object> params) {
        try {
            Long userId = Long.parseLong(params.get("userId").toString());
            String avatar = params.get("avatar").toString();

            User user = new User();
            user.setId(userId);
            user.setAvatar(avatar);

            int count = userService.updateUser(user);
            if (count > 0) {
                // 返回更新后的用户信息
                User updatedUser = userService.getUserById(userId);
                updatedUser.setPassword(null);
                return Result.success(updatedUser);
            }
            return Result.error("更新头像失败");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("更新头像异常：" + e.getMessage());
        }
    }
}