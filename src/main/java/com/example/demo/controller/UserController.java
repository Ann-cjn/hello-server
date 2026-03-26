package com.example.demo.controller;

import com.example.demo.entity.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    // 1. 查询用户（根据ID）
    @GetMapping("/{id}")
    public String getUser(@PathVariable Long id) {
        return "查询成功，用户ID：" + id;
    }

    // 2. 新增用户
    @PostMapping
    public String createUser(@RequestBody User user) {
        return "新增成功，用户ID：" + user.getId() + "，姓名：" + user.getName();
    }

    // 3. 修改用户
    @PutMapping("/{id}")
    public String updateUser(@PathVariable Long id, @RequestBody User user) {
        return "修改成功，用户ID：" + id + "，新姓名：" + user.getName();
    }

    // 4. 删除用户
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        return "删除成功，用户ID：" + id;
    }
}