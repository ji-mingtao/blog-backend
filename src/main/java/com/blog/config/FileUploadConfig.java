package com.blog.config;

import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * 文件上传配置类
 * 读取application.yml中的文件上传配置
 * @author jimingtao
 */
@Getter
@Configuration
@ConfigurationProperties(prefix = "file.upload")
public class FileUploadConfig {

    /**
     * 文件上传根目录（绝对路径）
     */
    private String path;

    /**
     * 最大文件大小
     */
    private long maxSize;

    public void setPath(String path) {
        this.path = path;
    }

    public void setMaxSize(long maxSize) {
        this.maxSize = maxSize;
    }
}