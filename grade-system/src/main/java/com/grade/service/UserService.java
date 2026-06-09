package com.grade.service;

import com.grade.entity.User;
import com.grade.util.R;

public interface UserService {
    R<User> login(String username, String password);
}