package com.example.project5maven.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.project5maven.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户 Mapper 接口，继承 BaseMapper 自带 CRUD
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
    // 无需手写方法，BaseMapper 已包含增删改查
}