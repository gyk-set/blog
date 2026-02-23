package com.example.blogdemo.controller;

import com.example.blogdemo.common.Result;
import com.example.blogdemo.entity.Article;
import com.example.blogdemo.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/article")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    // 获取所有文章
    @GetMapping("/list")
    public Result list() {
        try {
            List<Article> articles = articleService.getAllArticles();
            return Result.success(articles);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("获取文章列表失败：" + e.getMessage());
        }
    }

    // 根据分类ID获取文章
    @GetMapping("/category/{categoryId}")
    public Result getByCategory(@PathVariable Long categoryId) {
        try {
            List<Article> articles = articleService.getArticlesByCategory(categoryId);
            return Result.success(articles);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("获取分类文章失败：" + e.getMessage());
        }
    }

    // 根据ID获取文章
    @GetMapping("/{id}")
    public Result getById(@PathVariable Long id) {
        try {
            Article article = articleService.getArticleById(id);
            return Result.success(article);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("获取文章失败：" + e.getMessage());
        }
    }

    // 新增文章
    @PostMapping("/add")
    public Result add(@RequestBody Article article) {
        try {
            // 打印接收到的数据，用于调试
            System.out.println("接收到的文章数据：" + article);

            int count = articleService.addArticle(article);
            return count > 0 ? Result.success("新增成功") : Result.error("新增失败");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("新增文章异常：" + e.getMessage());
        }
    }

    // 修改文章
    @PostMapping("/update")
    public Result update(@RequestBody Article article) {
        try {
            int count = articleService.updateArticle(article);
            return count > 0 ? Result.success("修改成功") : Result.error("修改失败");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("修改文章异常：" + e.getMessage());
        }
    }

    // 删除文章
    @GetMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        try {
            int count = articleService.deleteArticle(id);
            return count > 0 ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("删除文章异常：" + e.getMessage());
        }
    }
    // 在 ArticleController.java 中添加搜索方法
    @GetMapping("/search")
    public Result searchArticles(@RequestParam String keyword) {
        try {
            List<Article> articles = articleService.searchArticles(keyword);
            return Result.success(articles);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("搜索文章失败：" + e.getMessage());
        }
    }
}