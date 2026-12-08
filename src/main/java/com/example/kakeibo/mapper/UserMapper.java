package com.example.kakeibo.mapper;

import com.example.kakeibo.dto.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    @Select("SELECT id, username, password, created_at FROM users WHERE username = #{username}")
    User selectUserByUsername(String username);

}
