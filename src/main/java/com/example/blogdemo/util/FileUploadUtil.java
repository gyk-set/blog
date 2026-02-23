package com.example.blogdemo.util;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.UUID;

@Component
public class FileUploadUtil {
    // 图片本地存储路径（手动创建此文件夹：D:/blog-demo/upload/）
    private static final String UPLOAD_PATH = "D:/blog-demo/upload/";
    // 前端访问图片的虚拟路径（和后端端口一致）
    private static final String ACCESS_URL = "http://localhost:8080/upload/";

    // 上传图片并返回前端可访问的URL
    public String uploadImage(MultipartFile file) {
        try {
            // 判空
            if (file.isEmpty() || file.getOriginalFilename() == null) {
                return null;
            }
            // 获取文件后缀（.jpg/.png）
            String suffix = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf("."));
            // 生成唯一文件名（避免重复覆盖）
            String fileName = UUID.randomUUID().toString() + suffix;
            // 创建存储目录（不存在则自动创建）
            File dir = new File(UPLOAD_PATH);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            // 写入文件到本地
            File targetFile = new File(UPLOAD_PATH + fileName);
            file.transferTo(targetFile);
            // 返回前端可访问的完整URL
            return ACCESS_URL + fileName;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}