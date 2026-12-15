package com.example.practice.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.practice.mapper.UserMapper;
import com.example.practice.model.entity.User;
import com.example.practice.service.UserService;
import org.springframework.stereotype.Service;

/**
 * 用户 服务层实现。
 *
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public void saveUser(User user) {
        // MyBatis-Plus 的 insert 方法，自动处理雪花 ID
        this.save(user);
    }
}
