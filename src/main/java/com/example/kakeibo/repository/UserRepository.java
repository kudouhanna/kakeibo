package com.example.kakeibo.repository;

import com.example.kakeibo.dto.User;
import com.example.kakeibo.mapper.UserMapper;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

    private final UserMapper userMapper;

    public UserRepository(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public User selectUserByUsername(String username){
        return userMapper.selectUserByUsername(username);
    }

    public void insertUser(String username, String password){
        userMapper.insertUser(username, password);
    }
}
