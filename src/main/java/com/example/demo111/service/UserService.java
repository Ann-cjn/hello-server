package com.example.demo111.service;

import com.example.demo111.common.Result;
import com.example.demo111.dto.UserDTO;

public interface UserService {
    Result<String> register(UserDTO userDTO);
    Result<String> login(UserDTO userDTO);
}