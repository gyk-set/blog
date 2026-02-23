package com.example.blogdemo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.blogdemo.entity.Comment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CommentMapper extends BaseMapper<Comment> {

    @Select("SELECT id, article_id, user_id, content, create_time, parent_id, reply_to_id, like_count, status FROM comment WHERE article_id = #{articleId} AND status = 0 ORDER BY create_time DESC")
    List<Comment> selectByArticleId(Long articleId);

    @Select("SELECT id, article_id, user_id, content, create_time, parent_id, reply_to_id, like_count, status FROM comment WHERE parent_id = #{parentId} AND status = 0 ORDER BY create_time ASC")
    List<Comment> selectReplies(Long parentId);
}