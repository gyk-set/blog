package com.example.blogdemo.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.blogdemo.entity.User;
import com.example.blogdemo.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    @Lazy // 也添加 @Lazy 注解
    private FollowService followService;

    public User login(String username, String password) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", username).eq("password", password);
        return userMapper.selectOne(wrapper);
    }

    public boolean register(User user) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", user.getUsername());
        User existingUser = userMapper.selectOne(wrapper);

        if (existingUser != null) {
            return false;
        }

        if (user.getNickname() == null || user.getNickname().isEmpty()) {
            user.setNickname(user.getUsername());
        }
        if (user.getRole() == null) {
            user.setRole("user");
        }
        if (user.getStatus() == null) {
            user.setStatus(0);
        }
        if (user.getFansCount() == null) {
            user.setFansCount(0);
        }
        if (user.getFollowingCount() == null) {
            user.setFollowingCount(0);
        }
        user.setCreateTime(new java.util.Date());

        int result = userMapper.insert(user);
        return result > 0;
    }

    public User findByUsername(String username) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", username);
        return userMapper.selectOne(wrapper);
    }

    public boolean updatePassword(String username, String newPassword) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", username);

        User user = userMapper.selectOne(wrapper);
        if (user != null) {
            user.setPassword(newPassword);
            int result = userMapper.updateById(user);
            return result > 0;
        }
        return false;
    }

    public User getUserById(Long id) {
        return userMapper.selectById(id);
    }

    public int updateUser(User user) {
        return userMapper.updateById(user);
    }

    public List<User> getAllUsers() {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.select("id", "username", "nickname", "avatar", "role", "status", "email", "phone", "bio", "create_time", "fans_count", "following_count")
                .orderByDesc("id");
        return userMapper.selectList(wrapper);
    }

    // 获取所有用户，并设置当前用户是否已关注
    public List<User> getAllUsersWithFollowStatus(Long currentUserId) {
        List<User> users = getAllUsers();

        // 为每个用户设置是否被当前用户关注
        if (currentUserId != null) {
            users.forEach(user -> {
                boolean isFollowed = followService.isFollowed(currentUserId, user.getId());
                user.setIsFollowed(isFollowed);
            });
        }

        return users;
    }

    public boolean deleteUser(Long userId) {
        int result = userMapper.deleteById(userId);
        return result > 0;
    }

    public boolean updateUserStatus(Long userId, Integer status) {
        User user = new User();
        user.setId(userId);
        user.setStatus(status);
        int result = userMapper.updateById(user);
        return result > 0;
    }

    public long getTotalUsers() {
        return userMapper.selectCount(null);
    }

    public void incrementFansCount(Long userId) {
        User user = getUserById(userId);
        if (user != null) {
            user.setFansCount(user.getFansCount() + 1);
            userMapper.updateById(user);
        }
    }

    public void decrementFansCount(Long userId) {
        User user = getUserById(userId);
        if (user != null && user.getFansCount() > 0) {
            user.setFansCount(user.getFansCount() - 1);
            userMapper.updateById(user);
        }
    }

    public void incrementFollowingCount(Long userId) {
        User user = getUserById(userId);
        if (user != null) {
            user.setFollowingCount(user.getFollowingCount() + 1);
            userMapper.updateById(user);
        }
    }

    public void decrementFollowingCount(Long userId) {
        User user = getUserById(userId);
        if (user != null && user.getFollowingCount() > 0) {
            user.setFollowingCount(user.getFollowingCount() - 1);
            userMapper.updateById(user);
        }
    }
}