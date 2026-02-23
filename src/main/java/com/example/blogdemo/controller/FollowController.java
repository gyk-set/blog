package com.example.blogdemo.controller;

import com.example.blogdemo.common.Result;
import com.example.blogdemo.entity.User;
import com.example.blogdemo.service.FollowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/follow")
public class FollowController {

    @Autowired
    private FollowService followService;

    // 关注用户
    @PostMapping("/{userId}")
    public Result followUser(@PathVariable Long userId, @RequestBody Map<String, Long> params) {
        Long followerId = params.get("followerId");
        try {
            boolean success = followService.follow(followerId, userId);
            return success ? Result.success("关注成功") : Result.error("关注失败");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("关注失败：" + e.getMessage());
        }
    }

    // 取消关注
    @DeleteMapping("/{userId}")
    public Result unfollowUser(@PathVariable Long userId, @RequestParam Long followerId) {
        try {
            boolean success = followService.unfollow(followerId, userId);
            return success ? Result.success("取消关注成功") : Result.error("取消关注失败");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("取消关注失败：" + e.getMessage());
        }
    }

    // 检查是否已关注
    @GetMapping("/check")
    public Result checkFollow(@RequestParam Long followerId, @RequestParam Long userId) {
        try {
            boolean isFollowed = followService.isFollowed(followerId, userId);
            return Result.success(isFollowed);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("检查失败：" + e.getMessage());
        }
    }

    // 获取粉丝数
    @GetMapping("/{userId}/fans/count")
    public Result getFansCount(@PathVariable Long userId) {
        try {
            int count = followService.getFansCount(userId);
            return Result.success(count);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("获取粉丝数失败：" + e.getMessage());
        }
    }

    // 获取关注数
    @GetMapping("/{userId}/following/count")
    public Result getFollowingCount(@PathVariable Long userId) {
        try {
            int count = followService.getFollowingCount(userId);
            return Result.success(count);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("获取关注数失败：" + e.getMessage());
        }
    }

    // 获取粉丝列表
    @GetMapping("/{userId}/fans")
    public Result getFansList(@PathVariable Long userId) {
        try {
            List<User> fans = followService.getFansList(userId);
            return Result.success(fans);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("获取粉丝列表失败：" + e.getMessage());
        }
    }

    // 获取关注列表
    @GetMapping("/{userId}/following")
    public Result getFollowingList(@PathVariable Long userId) {
        try {
            List<User> following = followService.getFollowingList(userId);
            return Result.success(following);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("获取关注列表失败：" + e.getMessage());
        }
    }
}