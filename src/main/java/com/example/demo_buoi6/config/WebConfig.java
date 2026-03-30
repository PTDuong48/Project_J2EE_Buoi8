package com.example.demo_buoi6.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        Path uploadDir = Paths.get("public/images");
        String uploadPath = uploadDir.toFile().getAbsolutePath();

        // Đảm bảo định dạng chuẩn của file URL
        registry.addResourceHandler("/images/**").addResourceLocations("file:/" + uploadPath + "/");
    }
}
