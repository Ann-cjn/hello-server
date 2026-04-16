package com.example.project7.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.project7.entity.UserInfo;
import com.example.project7.vo.UserDetailVO;

public interface UserService extends IService<UserInfo> {
    UserDetailVO getUserDetail(Long userId);
}