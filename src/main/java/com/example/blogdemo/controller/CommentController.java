package com.example.blogdemo.controller;

import com.example.blogdemo.common.Result;
import com.example.blogdemo.entity.Comment;
import com.example.blogdemo.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/comment")
public class CommentController {

    @Autowired
    private CommentService commentService;

    // 获取文章评论
    @GetMapping("/article/{articleId}")
    public Result getCommentsByArticle(@PathVariable Long articleId) {
        try {
            List<Comment> comments = commentService.getCommentsByArticle(articleId);
            return Result.success(comments);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("获取评论失败：" + e.getMessage());
        }
    }

    // 发表评论
    @PostMapping("/add")
    public Result addComment(@RequestBody Comment comment) {
        try {
            int count = commentService.addComment(comment);
            return count > 0 ? Result.success("评论成功") : Result.error("评论失败");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("评论失败：" + e.getMessage());
        }
    }

    // 删除评论
    @DeleteMapping("/{commentId}")
    public Result deleteComment(@PathVariable Long commentId, @RequestParam Long userId) {
        try {
            boolean success = commentService.deleteComment(commentId, userId);
            return success ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("删除失败：" + e.getMessage());
        }
    }

    // 点赞评论
    @PostMapping("/{commentId}/like")
    public Result likeComment(@PathVariable Long commentId) {
        try {
            int count = commentService.likeComment(commentId);
            return Result.success(count);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("点赞失败：" + e.getMessage());
        }
    }

    // 回复评论
    @PostMapping("/reply")
    public Result replyComment(@RequestBody Comment reply) {
        try {
            int count = commentService.replyComment(reply);
            return count > 0 ? Result.success("回复成功") : Result.error("回复失败");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("回复失败：" + e.getMessage());
        }
    }
}