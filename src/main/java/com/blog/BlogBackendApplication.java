package com.blog;

import jakarta.annotation.PostConstruct;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

/**
 * @author jimingtao
 */
@SpringBootApplication
@ComponentScan(basePackages = {"com.blog"})
@MapperScan(value = {"com.blog.mapper"})
@EnableAspectJAutoProxy
public class BlogBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(BlogBackendApplication.class, args);
    }

    @PostConstruct
    public void test() {
        System.err.println("== Spring已启动 ==");
    }

}

