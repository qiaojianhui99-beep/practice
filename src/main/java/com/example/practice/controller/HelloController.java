package com.example.practice.controller;

import com.example.practice.common.BaseResponse;
import com.example.practice.common.ResultUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/health")
public class HelloController {

    @GetMapping("/")
    public BaseResponse<String> sayHello() {
        log.info("有人访问了 hello 接口！");
        return ResultUtils.success("ok，你的第一个 Spring Boot 接口跑通了！");
    }
}