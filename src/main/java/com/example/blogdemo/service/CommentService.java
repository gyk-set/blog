package com.example.blogdemo.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.blogdemo.entity.Comment;
import com.example.blogdemo.entity.User;
import com.example.blogdemo.mapper.CommentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    @Autowired
    private CommentMapper commentMapper;

    @Autowired
    private UserService userService;

    @Autowired
    private ArticleService articleService;

    // 获取文章评论
    public List<Comment> getCommentsByArticle(Long articleId) {
        // 使用自定义查询，避免查询不存在的字段
        List<Comment> comments = commentMapper.selectByArticleId(articleId);

        // 加载用户信息和回复
        comments.forEach(comment -> {
            // 加载评论用户信息
            User user = userService.getUserById(comment.getUserId());
            if (user != null) {
                comment.setUserName(user.getNickname() != null ? user.getNickname() : user.getUsername());
                comment.setUserAvatar(user.getAvatar());
            }

            // 加载回复
            loadReplies(comment);
        });

        return comments;
    }

    // 加载回复
    private void loadReplies(Comment comment) {
        List<Comment> replies = commentMapper.selectReplies(comment.getId());

        // 为每个回复加载用户信息
        replies.forEach(reply -> {
            User user = userService.getUserById(reply.getUserId());
            if (user != null) {
                reply.setUserName(user.getNickname() != null ? user.getNickname() : user.getUsername());
                reply.setUserAvatar(user.getAvatar());
            }
        });

        comment.setReplies(replies);
    }

    // 添加评论
    public int addComment(Comment comment) {
        comment.setCreateTime(new java.util.Date());
        comment.setLikeCount(0);
        comment.setStatus(0);
        if (comment.getParentId() == null) {
            comment.setParentId(0L);
        }

        int result = commentMapper.insert(comment);

        // 更新文章评论数
        if (result > 0) {
            articleService.incrementCommentCount(comment.getArticleId());
        }

        return result;
    }

    // 回复评论
    public int replyComment(Comment reply) {
        reply.setCreateTime(new java.util.Date());
        reply.setLikeCount(0);
        reply.setStatus(0);

        int result = commentMapper.insert(reply);

        // 更新文章评论数
        if (result > 0) {
            articleService.incrementCommentCount(reply.getArticleId());
        }

        return result;
    }

    // 删除评论
    public boolean deleteComment(Long commentId, Long userId) {
        Comment comment = commentMapper.selectById(commentId);
        if (comment == null) return false;

        // 检查权限（评论作者或管理员）
        User user = userService.getUserById(userId);
        if (!comment.getUserId().equals(userId) && !"admin".equals(user.getRole())) {
            return false;
        }

        comment.setStatus(1); // 逻辑删除
        int result = commentMapper.updateById(comment);

        // 更新文章评论数
        if (result > 0) {
            articleService.decrementCommentCount(comment.getArticleId());
        }

        return result > 0;
    }

    // 点赞评论
    public int likeComment(Long commentId) {
        Comment comment = commentMapper.selectById(commentId);
        if (comment != null) {
            comment.setLikeCount(comment.getLikeCount() + 1);
            commentMapper.updateById(comment);
            return comment.getLikeCount();
        }
        return 0;
    }
}