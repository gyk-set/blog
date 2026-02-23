package com.example.blogdemo.service;

import com.example.blogdemo.entity.Category;
import com.example.blogdemo.mapper.CategoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryMapper categoryMapper;

    // 获取所有分类
    public List<Category> getAllCategories() {
        return categoryMapper.selectList(null);
    }
}