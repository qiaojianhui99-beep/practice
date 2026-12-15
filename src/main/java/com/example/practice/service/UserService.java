package com.example.practice.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.practice.model.entity.User;

public interface UserService extends IService<User> {
    // 新增：保存用户
    void saveUser(User user);
}
