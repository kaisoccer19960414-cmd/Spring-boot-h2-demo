package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    // Springが裏側で自動的にDBの窓口（Mapper）をガッチャンコしてくれる（DI）
    private final MemoMapper memoMapper;

    public HelloController(MemoMapper memoMapper) {
        this.memoMapper = memoMapper;
    }

    // 【実験1】URLの後ろに文字を入れてアクセスすると、DBに保存する
    // 例： http://localhost:8080/save?text=ジェミタソ
    @GetMapping("/save")
    public String save(@RequestParam("text") String text) {
        memoMapper.insert(text);
        return "DBに保存成功：「" + text + "」";
    }

    // 【実験2】アクセスすると、DBから最新の文字を取り出して画面に表示する
    // 例： http://localhost:8080/show
    @GetMapping("/show")
    public String show() {
        String latestText = memoMapper.findLatest();
        if (latestText == null) {
            return "まだDBは空っぽやで";
        }
        return "DBから取り出した最新データ：「" + latestText + "」";
    }
}