package com.grade.service.impl;

import com.grade.entity.User;
import com.grade.mapper.UserMapper;
import com.grade.service.UserService;
import com.grade.util.R;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class UserServiceImpl implements UserService {

    // 同样换成 @Autowired
    @Autowired
    private UserMapper userMapper;

    @Override
    public R<User> login(String username, String password) {
        User user = userMapper.findByUsername(username);
        if (user == null) {
            return R.fail("账号不存在");
        }
        if (!user.getPassword().equals(password)) {
            return R.fail("密码错误");
        }
        return R.ok(user);
    }
}