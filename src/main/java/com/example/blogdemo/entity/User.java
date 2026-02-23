package com.example.blogdemo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.util.Date;

@Data
@TableName("user")
public class User {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String username;
    private String password;
    private String nickname;
    private String avatar;
    private String role;
    private Integer status;
    private String email;
    private String phone;
    private String bio;
    private Date createTime;
    private Integer fansCount;
    private Integer followingCount;

    // 使用 @TableField(exist = false) 标记这不是数据库字段
    @TableField(exist = false)
    private Boolean isFollowed; // 当前用户是否已关注（非数据库字段）
}