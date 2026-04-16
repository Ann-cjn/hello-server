package com.example.project7;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.project7.mapper")
public class Project7Application {
    public static void main(String[] args) {
        SpringApplication.run(Project7Application.class, args);
    }
}