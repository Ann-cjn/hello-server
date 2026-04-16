package com.example.project7.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.project7.entity.UserInfo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserInfoMapper extends BaseMapper<UserInfo> {
}