package com.example.project7.controller;

import com.example.project7.entity.UserInfo;
import com.example.project7.service.UserService;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;  // 这里改了！
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;

    @GetMapping("/list")
    public List<UserInfo> list() {
        return userService.list();
    }

    @PostMapping("/add")
    public String add(@RequestBody UserInfo userInfo) {
        userService.save(userInfo);
        return "添加成功";
    }

    @GetMapping("/get/{id}")
    public UserInfo get(@PathVariable Long id) {
        return userService.getById(id);
    }
}