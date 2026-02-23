package com.example.blogdemo.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.blogdemo.entity.Article;
import com.example.blogdemo.entity.User;
import com.example.blogdemo.mapper.ArticleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleService {

    @Autowired
    private ArticleMapper articleMapper;

    @Autowired
    private UserService userService;

    public List<Article> getAllArticles() {
        System.out.println("====== 开始查询所有文章 ======");

        // 使用自定义查询，避免查询不存在的字段
        List<Article> articles = articleMapper.selectAllArticles();

        // 为每篇文章设置作者信息
        if (articles != null) {
            for (Article article : articles) {
                setAuthorInfo(article);
            }
            System.out.println("查询到 " + articles.size() + " 篇文章");
        }

        return articles;
    }

    // 设置作者信息
    private void setAuthorInfo(Article article) {
        if (article.getUserId() != null) {
            User author = userService.getUserById(article.getUserId());
            if (author != null) {
                article.setAuthorName(author.getNickname() != null ? author.getNickname() : author.getUsername());
                article.setAuthorAvatar(author.getAvatar());
            }
        }
    }

    public List<Article> searchArticles(String keyword) {
        QueryWrapper<Article> wrapper = new QueryWrapper<>();
        wrapper.like("title", keyword)
                .or()
                .like("content", keyword)
                .orderByDesc("create_time");

        // 使用 MyBatis-Plus 的 selectList，但只查询存在的字段
        wrapper.select("id", "title", "content", "create_time", "update_time", "user_id", "category_id", "cover_image", "view_count", "comment_count");
        List<Article> articles = articleMapper.selectList(wrapper);

        // 设置作者信息
        if (articles != null) {
            for (Article article : articles) {
                setAuthorInfo(article);
            }
        }

        return articles;
    }

    public Article getArticleById(Long id) {
        Article article = articleMapper.selectById(id);
        if (article != null) {
            // 增加阅读数
            article.setViewCount(article.getViewCount() + 1);
            articleMapper.updateById(article);

            // 设置作者信息
            setAuthorInfo(article);
        }
        return article;
    }

    public int addArticle(Article article) {
        article.setCreateTime(new java.util.Date());
        article.setViewCount(0);
        article.setCommentCount(0);
        return articleMapper.insert(article);
    }

    public int updateArticle(Article article) {
        article.setUpdateTime(new java.util.Date());
        return articleMapper.updateById(article);
    }

    public int deleteArticle(Long id) {
        return articleMapper.deleteById(id);
    }

    public List<Article> getArticlesByCategory(Long categoryId) {
        QueryWrapper<Article> wrapper = new QueryWrapper<>();
        wrapper.eq("category_id", categoryId)
                .orderByDesc("create_time");

        // 只查询存在的字段
        wrapper.select("id", "title", "content", "create_time", "update_time", "user_id", "category_id", "cover_image", "view_count", "comment_count");
        List<Article> articles = articleMapper.selectList(wrapper);

        // 设置作者信息
        if (articles != null) {
            for (Article article : articles) {
                setAuthorInfo(article);
            }
        }

        return articles;
    }

    public List<Article> getArticlesByUserId(Long userId) {
        QueryWrapper<Article> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId)
                .orderByDesc("create_time");

        // 只查询存在的字段
        wrapper.select("id", "title", "content", "create_time", "update_time", "user_id", "category_id", "cover_image", "view_count", "comment_count");
        List<Article> articles = articleMapper.selectList(wrapper);

        // 设置作者信息
        if (articles != null) {
            for (Article article : articles) {
                setAuthorInfo(article);
            }
        }

        return articles;
    }

    public void deleteArticlesByUserId(Long userId) {
        QueryWrapper<Article> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId);
        articleMapper.delete(wrapper);
    }

    public long getTotalArticles() {
        return articleMapper.selectCount(null);
    }

    public long getTodayArticles() {
        QueryWrapper<Article> wrapper = new QueryWrapper<>();
        wrapper.apply("DATE(create_time) = CURDATE()");
        return articleMapper.selectCount(wrapper);
    }

    public void incrementCommentCount(Long articleId) {
        Article article = articleMapper.selectById(articleId);
        if (article != null) {
            article.setCommentCount(article.getCommentCount() + 1);
            articleMapper.updateById(article);
        }
    }

    public void decrementCommentCount(Long articleId) {
        Article article = articleMapper.selectById(articleId);
        if (article != null && article.getCommentCount() > 0) {
            article.setCommentCount(article.getCommentCount() - 1);
            articleMapper.updateById(article);
        }
    }
}