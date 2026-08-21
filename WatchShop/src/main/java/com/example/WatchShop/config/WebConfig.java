package com.example.WatchShop.config;

import jakarta.annotation.Nullable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.Objects;

@Configuration
public class WebConfig {

    @Bean
    public WebMvcConfigurer webMvcConfigurer() {
        return new WebMvcConfigurer() {

            // 1. Cấu hình CORS (Giữ nguyên của bạn)
            @Override
            public void addCorsMappings(@Nullable CorsRegistry registry) {
                Objects.requireNonNull(registry)
                        .addMapping("/**")
                        .allowedOrigins("*")
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH")
                        .allowedHeaders("*");
            }

            @Override
            public void addResourceHandlers(ResourceHandlerRegistry registry) {
                String uploadDir = System.getProperty("user.dir") + "/uploads/image/";

                registry.addResourceHandler("/api/image/**")
                        .addResourceLocations("file:" + uploadDir);
            }
        };
    }
}