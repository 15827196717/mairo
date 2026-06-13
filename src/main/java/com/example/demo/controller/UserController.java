package com.example.demo.controller;

import com.example.demo.dto.UserDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Controller
public class UserController {

    @GetMapping("/users")
    public String userList(Model model) {
        // 1. 传递普通变量
        model.addAttribute("adminName", "超级管理员");
        model.addAttribute("currentTime", new Date());

        // 2. 模拟传递一个用户列表（实际开发中从数据库查询）
        List<UserDTO> users = Arrays.asList(
                new UserDTO(1, "张三", "zhangsan@test.com", true),
                new UserDTO(2, "李四", "lisi@test.com", false),
                new UserDTO(3, "王五", "wangwu@test.com", true)
        );
        model.addAttribute("userList", users);

        // 3. 传递一个空的表单对象用于前端绑定
        model.addAttribute("newUser", new UserDTO());

        // 返回 templates 目录下的 user-list.html
        return "user-list";
    }
}