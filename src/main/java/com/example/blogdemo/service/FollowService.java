package com.example.blogdemo.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.blogdemo.entity.Follow;
import com.example.blogdemo.entity.User;
import com.example.blogdemo.mapper.FollowMapper;
import com.example.blogdemo.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FollowService {

    @Autowired
    private FollowMapper followMapper;

    @Autowired
    private UserMapper userMapper;

    // 关注
    @Transactional
    public boolean follow(Long followerId, Long userId) {
        // 不能关注自己
        if (followerId.equals(userId)) {
            return false;
        }

        // 检查是否已关注
        QueryWrapper<Follow> wrapper = new QueryWrapper<>();
        wrapper.eq("follower_id", followerId)
                .eq("user_id", userId);
        if (followMapper.selectCount(wrapper) > 0) {
            return false;
        }

        Follow follow = new Follow();
        follow.setFollowerId(followerId);
        follow.setUserId(userId);
        follow.setCreateTime(new java.util.Date());

        int result = followMapper.insert(follow);

        // 更新用户的粉丝数和关注数
        if (result > 0) {
            // 增加被关注者的粉丝数
            User followedUser = userMapper.selectById(userId);
            if (followedUser != null) {
                followedUser.setFansCount(followedUser.getFansCount() + 1);
                userMapper.updateById(followedUser);
            }

            // 增加关注者的关注数
            User follower = userMapper.selectById(followerId);
            if (follower != null) {
                follower.setFollowingCount(follower.getFollowingCount() + 1);
                userMapper.updateById(follower);
            }
        }

        return result > 0;
    }

    // 取消关注
    @Transactional
    public boolean unfollow(Long followerId, Long userId) {
        QueryWrapper<Follow> wrapper = new QueryWrapper<>();
        wrapper.eq("follower_id", followerId)
                .eq("user_id", userId);

        int result = followMapper.delete(wrapper);

        if (result > 0) {
            // 减少被关注者的粉丝数
            User followedUser = userMapper.selectById(userId);
            if (followedUser != null && followedUser.getFansCount() > 0) {
                followedUser.setFansCount(followedUser.getFansCount() - 1);
                userMapper.updateById(followedUser);
            }

            // 减少关注者的关注数
            User follower = userMapper.selectById(followerId);
            if (follower != null && follower.getFollowingCount() > 0) {
                follower.setFollowingCount(follower.getFollowingCount() - 1);
                userMapper.updateById(follower);
            }
        }

        return result > 0;
    }

    // 检查是否已关注
    public boolean isFollowed(Long followerId, Long userId) {
        QueryWrapper<Follow> wrapper = new QueryWrapper<>();
        wrapper.eq("follower_id", followerId)
                .eq("user_id", userId);
        return followMapper.selectCount(wrapper) > 0;
    }

    // 获取粉丝数
    public int getFansCount(Long userId) {
        QueryWrapper<Follow> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId);
        return Math.toIntExact(followMapper.selectCount(wrapper));
    }

    // 获取关注数
    public int getFollowingCount(Long followerId) {
        QueryWrapper<Follow> wrapper = new QueryWrapper<>();
        wrapper.eq("follower_id", followerId);
        return Math.toIntExact(followMapper.selectCount(wrapper));
    }

    // 获取粉丝列表
    public List<User> getFansList(Long userId) {
        // 查询所有关注了该用户的记录
        QueryWrapper<Follow> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId);
        List<Follow> follows = followMapper.selectList(wrapper);

        // 获取粉丝ID列表
        List<Long> followerIds = follows.stream()
                .map(Follow::getFollowerId)
                .collect(Collectors.toList());

        if (followerIds.isEmpty()) {
            return new ArrayList<>();
        }

        // 查询粉丝信息
        QueryWrapper<User> userWrapper = new QueryWrapper<>();
        userWrapper.in("id", followerIds);
        List<User> fans = userMapper.selectList(userWrapper);

        // 隐藏密码
        fans.forEach(user -> user.setPassword(null));

        return fans;
    }

    // 获取关注列表
    public List<User> getFollowingList(Long followerId) {
        // 查询该用户关注的所有记录
        QueryWrapper<Follow> wrapper = new QueryWrapper<>();
        wrapper.eq("follower_id", followerId);
        List<Follow> follows = followMapper.selectList(wrapper);

        // 获取被关注者ID列表
        List<Long> userIds = follows.stream()
                .map(Follow::getUserId)
                .collect(Collectors.toList());

        if (userIds.isEmpty()) {
            return new ArrayList<>();
        }

        // 查询被关注者信息
        QueryWrapper<User> userWrapper = new QueryWrapper<>();
        userWrapper.in("id", userIds);
        List<User> following = userMapper.selectList(userWrapper);

        // 隐藏密码
        following.forEach(user -> user.setPassword(null));

        return following;
    }
}