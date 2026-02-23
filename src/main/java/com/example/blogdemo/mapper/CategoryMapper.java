package com.example.blogdemo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.blogdemo.entity.Category;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

@Mapper
@Repository // 新增这个注解，解决 Spring 3.x Bean 扫描类型问题
public interface CategoryMapper extends BaseMapper<Category> {
}