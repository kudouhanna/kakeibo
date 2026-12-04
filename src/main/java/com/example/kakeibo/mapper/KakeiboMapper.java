package com.example.kakeibo.mapper;

import com.example.kakeibo.dto.Kakeibo;
import org.apache.ibatis.annotations.*;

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

    @Delete("DELETE FROM kakeibo WHERE id = #{id}")
    int delete(long id);

    @Update("UPDATE kakeibo SET title = #{title}, amount = #{amount}, type = #{type}, category = #{category}, date = #{date}, memo = #{memo} WHERE id = #{id}")
    int update(Kakeibo kakeibo);
}

