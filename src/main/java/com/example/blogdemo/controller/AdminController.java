package com.example.blogdemo.controller;

import com.example.blogdemo.common.Result;
import com.example.blogdemo.entity.User;
import com.example.blogdemo.entity.Article;
import com.example.blogdemo.service.UserService;
import com.example.blogdemo.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private ArticleService articleService;

    /**
     * 获取所有用户列表
     */
    @GetMapping("/users")
    public Result getAllUsers() {
        try {
            // 这里不传currentUserId，因为管理员页面不需要关注状态
            List<User> users = userService.getAllUsers();
            // 隐藏密码
            users.forEach(user -> user.setPassword(null));
            return Result.success(users);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("获取用户列表失败：" + e.getMessage());
        }
    }

    /**
     * 获取指定用户的文章
     */
    @GetMapping("/users/{userId}/articles")
    public Result getUserArticles(@PathVariable Long userId) {
        try {
            List<Article> articles = articleService.getArticlesByUserId(userId);
            return Result.success(articles);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("获取用户文章失败：" + e.getMessage());
        }
    }

    /**
     * 删除用户
     */
    @DeleteMapping("/users/{userId}")
    public Result deleteUser(@PathVariable Long userId) {
        try {
            // 先删除用户的所有文章
            articleService.deleteArticlesByUserId(userId);
            // 再删除用户
            boolean success = userService.deleteUser(userId);
            return success ? Result.success("用户删除成功") : Result.error("用户删除失败");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("删除用户失败：" + e.getMessage());
        }
    }

    /**
     * 封禁/解封用户
     */
    @PutMapping("/users/{userId}/status")
    public Result updateUserStatus(@PathVariable Long userId, @RequestBody Map<String, Object> params) {
        try {
            Integer status = (Integer) params.get("status");
            boolean success = userService.updateUserStatus(userId, status);
            return success ? Result.success("状态更新成功") : Result.error("状态更新失败");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("更新用户状态失败：" + e.getMessage());
        }
    }

    /**
     * 获取系统统计信息
     */
    @GetMapping("/stats")
    public Result getSystemStats() {
        try {
            Map<String, Object> stats = new HashMap<>();
            stats.put("totalUsers", userService.getTotalUsers());
            stats.put("totalArticles", articleService.getTotalArticles());
            stats.put("todayArticles", articleService.getTodayArticles());
            return Result.success(stats);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("获取统计信息失败：" + e.getMessage());
        }
    }
}