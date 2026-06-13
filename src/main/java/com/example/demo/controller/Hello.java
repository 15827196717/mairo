package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/hello")
public class Hello {

    @RequestMapping("/world")
    @ResponseBody
    public String hello() {
        return "Hello world!";
    }

    @GetMapping("/name")
    public String name(Model model) {
        // 向模板传递数据
        model.addAttribute("name", "张三");
        // 返回模板文件名（不需要加 .html 后缀）
        return "hello";
    }
}
