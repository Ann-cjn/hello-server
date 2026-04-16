package com.example.project7.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.project7.entity.UserInfo;
import com.example.project7.mapper.UserInfoMapper;
import com.example.project7.service.UserService;
import com.example.project7.vo.UserDetailVO;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserInfoMapper, UserInfo> implements UserService {

    @Override
    public UserDetailVO getUserDetail(Long userId) {
        UserInfo userInfo = this.getById(userId);
        UserDetailVO vo = new UserDetailVO();
        vo.setId(userInfo.getId());
        vo.setUsername(userInfo.getUsername());
        vo.setAge(userInfo.getAge());
        vo.setEmail(userInfo.getEmail());
        return vo;
    }
}