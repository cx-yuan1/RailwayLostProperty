package com.station.lostfound.config;

import com.station.lostfound.interceptor.LoginInterceptor;
import com.station.lostfound.interceptor.RoleInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web MVC配置
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Value("${app.upload-path}")
    private String uploadPath;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 登录拦截器（优先级高）
        registry.addInterceptor(new LoginInterceptor())
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/login",
                        "/register",
                        "/logout",
                        "/static/**",
                        "/css/**",
                        "/js/**",
                        "/images/**",
                        "/uploads/**",
                        "/images/**",
                        "/error",
                        "/access-denied"
                )
                .order(1);
        
        // 角色权限拦截器（在登录拦截器之后执行）
        registry.addInterceptor(new RoleInterceptor())
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/login",
                        "/register",
                        "/logout",
                        "/index",
                        "/",
                        "/static/**",
                        "/css/**",
                        "/js/**",
                        "/images/**",
                        "/uploads/**",
                        "/images/**",
                        "/error",
                        "/access-denied",
                        "/user/profile",
                        "/user/updateProfile",
                        "/user/changePwd"
                )
                .order(2);
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 配置上传文件访问路径（使用静态资源目录）
        String projectPath = System.getProperty("user.dir");
        java.io.File uploadDir = new java.io.File(projectPath, uploadPath);
        String absolutePath = uploadDir.getAbsolutePath().replace("\\", "/");
        if (!absolutePath.endsWith("/")) {
            absolutePath += "/";
        }
        // 映射 /images/** 到实际的上传目录（开发时使用文件系统，生产时使用classpath）
        registry.addResourceHandler("/images/**")
                .addResourceLocations("file:" + absolutePath, "classpath:/static/images/");
        // 静态资源
        registry.addResourceHandler("/static/**")
                .addResourceLocations("classpath:/static/");
    }
}
