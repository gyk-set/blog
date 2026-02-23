package com.example.blogdemo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.blogdemo.entity.Article;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ArticleMapper extends BaseMapper<Article> {

    // 自定义查询，排除非数据库字段
    @Select("SELECT id, title, content, create_time, update_time, user_id, category_id, cover_image, view_count, comment_count FROM article ORDER BY create_time DESC")
    List<Article> selectAllArticles();
}