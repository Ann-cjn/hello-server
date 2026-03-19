package com.example.helloserver.controller;

import com.example.helloserver.common.BusinessException;
import com.example.helloserver.common.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    // 任务一原有接口（完全保留）
    @GetMapping("/{id}")
    public Result<String> getUserById(@PathVariable Long id) {
        String userData = "用户ID：" + id + "，姓名：测试用户";
        return Result.success(userData);
    }

    // 任务二新增：测试运行时异常（系统错误）
    @GetMapping("/runtime-error")
    public Result<Void> testRuntimeError() {
        throw new RuntimeException("模拟系统运行时异常");
    }

    // 任务二新增：测试自定义业务异常（业务错误）
    @GetMapping("/business-error")
    public Result<Void> testBusinessError() {
        throw new BusinessException("用户ID不存在，请检查参数");
    }
}