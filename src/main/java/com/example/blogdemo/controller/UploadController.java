package com.example.blogdemo.controller;

import com.example.blogdemo.common.Result;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@RestController
@RequestMapping("/api/upload")
public class UploadController {

    @Value("${file.upload.path:D:/blog-uploads/avatars/}")
    private String uploadPath;

    @Value("${file.access.url:http://localhost:8080}")
    private String accessUrl;

    @PostMapping("/avatar")
    public Result uploadAvatar(@RequestParam("file") MultipartFile file) {
        try {
            // 检查文件是否为空
            if (file.isEmpty()) {
                return Result.error("上传文件不能为空");
            }

            // 检查文件类型
            String originalFilename = file.getOriginalFilename();
            String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
            if (!suffix.matches("(?i)\\.(jpg|jpeg|png|gif|bmp)$")) {
                return Result.error("只能上传图片文件（jpg、jpeg、png、gif、bmp）");
            }

            // 检查文件大小（限制2MB）
            if (file.getSize() > 2 * 1024 * 1024) {
                return Result.error("文件大小不能超过2MB");
            }

            // 生成唯一文件名
            String fileName = UUID.randomUUID().toString() + suffix;

            // 创建保存目录（如果不存在）
            File dir = new File(uploadPath);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            // 保存文件
            File dest = new File(dir, fileName);
            file.transferTo(dest);

            // 生成访问URL
            String fileUrl = "/avatars/" + fileName;

            System.out.println("头像上传成功: " + fileUrl);
            return Result.success(fileUrl);
        } catch (IOException e) {
            e.printStackTrace();
            return Result.error("头像上传失败：" + e.getMessage());
        }
    }
}