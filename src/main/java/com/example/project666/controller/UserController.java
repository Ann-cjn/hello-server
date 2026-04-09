package com.example.project666.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.project666.entity.SysUser;
import com.example.project666.service.UserService;
import com.example.project666.util.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Resource
    private UserService userService;

    @GetMapping("/page")
    public Result<IPage<SysUser>> page() {
        Page<SysUser> page = new Page<>(1, 5);
        IPage<SysUser> userPage = userService.page(page);
        return Result.success(userPage);
    }
}