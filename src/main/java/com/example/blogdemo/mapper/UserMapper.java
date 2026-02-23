package com.example.blogdemo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.blogdemo.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserMapper extends BaseMapper<User> {

    // 自定义查询，排除非数据库字段
    @Select("SELECT id, username, password, nickname, avatar, role, status, email, phone, bio, create_time, fans_count, following_count FROM user ORDER BY id DESC")
    List<User> selectAllUsers();
}