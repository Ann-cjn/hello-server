package com.example.project5maven.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.project5maven.entity.User;
import com.example.project5maven.mapper.UserMapper;
import com.example.project5maven.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public List<User> listAll() {
        return list();
    }

    @Override
    public User getById(Long id) {
        return getById(id);
    }

    @Override
    @Transactional
    public boolean add(User user) {
        return save(user);
    }

    @Override
    public boolean update(User user) {
        return updateById(user);
    }

    @Override
    public boolean delete(Long id) {
        return removeById(id);
    }
}