package com.example.practice.controller;

import com.example.practice.common.BaseResponse;
import com.example.practice.common.ResultUtils;
import com.example.practice.model.dto.UserAddRequest;
import com.example.practice.model.entity.User;
import com.example.practice.service.UserService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@Slf4j
public class UserController {
    @Resource
    private UserService userService;

    @PostMapping
    public BaseResponse<String> addUser(@Validated @RequestBody UserAddRequest userAddRequest) {
        log.info("收到新增用户请求，用户名：{}", userAddRequest.getUsername());

        // 把 DTO 转换成 Entity（实际开发中会用 MapStruct 等工具，这里手动转）
        User user = new User();
        user.setUsername(userAddRequest.getUsername());
        user.setAge(userAddRequest.getAge());

        userService.saveUser(user);

        return ResultUtils.success("新增成功，用户ID是：" + user.getId());
    }
}
