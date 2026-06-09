package com.grade.controller;

import com.grade.entity.User;
import com.grade.service.UserService;
import com.grade.util.R;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/api/user")
@CrossOrigin
public class UserController {

    // 把 @Resource 换成 @Autowired（通用，不会报错）
    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public R<User> login(@RequestParam String username,
                         @RequestParam String password) {
        return userService.login(username, password);
    }
}