package com.example.blogdemo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.blogdemo.entity.Follow;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface FollowMapper extends BaseMapper<Follow> {
}