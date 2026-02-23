package com.example.blogdemo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.util.Date;

@Data
@TableName("article")
public class Article {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;
    private String content;
    private Date createTime;
    private Date updateTime;
    private Long userId;
    private Long categoryId;
    private String coverImage;
    private Integer viewCount;
    private Integer commentCount;

    // 非数据库字段，使用 @TableField(exist = false) 标记
    @TableField(exist = false)
    private String authorName;

    @TableField(exist = false)
    private String authorAvatar;
}