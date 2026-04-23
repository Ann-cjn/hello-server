package com.example.task8demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @PostMapping
    public String register() {
        return "注册成功";
    }

    @PostMapping("/login")
    public String login() {
        return "登录成功";
    }

    @GetMapping("/info")
    public String info() {
        return "用户信息";
    }
}