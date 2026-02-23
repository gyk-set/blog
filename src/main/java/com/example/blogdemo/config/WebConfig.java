package com.example.blogdemo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${file.upload.path:D:/blog-demo/avatars/}")  // 改成和配置文件一致
    private String uploadPath;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 确保路径以 / 结尾
        String path = uploadPath.endsWith("/") ? uploadPath : uploadPath + "/";

        registry.addResourceHandler("/avatars/**")
                .addResourceLocations("file:" + path);

        System.out.println("========== 静态资源映射 ==========");
        System.out.println("上传路径: " + path);
        System.out.println("访问URL: http://localhost:8080/avatars/文件名");
        System.out.println("=================================");
    }
}