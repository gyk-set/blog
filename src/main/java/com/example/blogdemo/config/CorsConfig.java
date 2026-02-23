package com.example.blogdemo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {
    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        // 允许所有前端域名
        //config.addAllowedOrigin("*");
        // 允许所有源（生产环境建议指定具体域名）
        config.addAllowedOriginPattern("*");
// 允许携带 Cookie（如果前端需要）
        config.setAllowCredentials(true);
// 暴露响应头（可选，方便前端获取自定义头）
        config.addExposedHeader("*");
        // 允许所有请求方法
        config.addAllowedMethod("*");
        // 允许所有请求头
        config.addAllowedHeader("*");
        // 构建配置源
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}