package com.example.blogdemo.controller;

import com.example.blogdemo.common.Result;
import com.example.blogdemo.entity.Category;
import com.example.blogdemo.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/category") // 统一 /api 前缀
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    /**
     * 获取所有分类
     * 前端请求路径：/api/category/list
     * @return 分类列表
     */
    @GetMapping("/list")
    public Result list() {
        try {
            List<Category> categories = categoryService.getAllCategories();
            return Result.success(categories);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("获取分类列表失败：" + e.getMessage());
        }
    }
}