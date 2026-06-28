package com.example.demo;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface MemoMapper {

    // 1. データをDBに保存する命令
    @Insert("INSERT INTO memo (content) VALUES (#{content})")
    void insert(String content);

    // 2. DBの一番最新のデータを1件だけ取り出す命令
    @Select("SELECT content FROM memo ORDER BY id DESC LIMIT 1")
    String findLatest();
}