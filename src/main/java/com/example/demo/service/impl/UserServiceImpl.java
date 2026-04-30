package com.example.demo.service.impl;

import com.example.demo.security.JwtUtil;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class UserServiceImpl implements UserDetailsService {

    private final JwtUtil jwtUtil;

    public UserServiceImpl(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    // 必须实现这个方法，否则过滤器无法加载用户信息
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 这里的密码可以随便写，因为我们用的是JWT认证，不需要密码校验
        return new User(username, "password", new ArrayList<>());
    }

    // 登录接口方法
    public String login(String username) {
        return jwtUtil.generateToken(username);
    }
}