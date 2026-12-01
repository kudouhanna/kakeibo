package com.example.kakeibo.mapper;

import com.example.kakeibo.dto.Kakeibo;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface KakeiboMapper {
    @Select("SELECT id, title, amount, type, category, date, memo, created_at FROM kakeibo ORDER BY date DESC")
    List<Kakeibo> findAll();

    @Insert("INSERT INTO kakeibo (title, amount, type, category, date, memo) VALUES (#{title}, #{amount}, #{type}, #{category}, #{date}, #{memo})")
    @Options(useGeneratedKeys = true, keyProperty = "id,createdAt", keyColumn = "id,created_at")
    int insert(Kakeibo kakeibo);

    @Select("SELECT id, title, amount, type, category, date, memo, created_at FROM kakeibo WHERE id = #{id}")
    Kakeibo findById(long id);
}

