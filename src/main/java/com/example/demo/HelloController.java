package com.example.demo;

import org.springframework.stereotype.Controller; // 💡 RestControllerから「Controller」に変更！
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping; // 💡 これが必要！
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller // 画面（HTML）を返すためのアノテーション
public class HelloController {

    private final MemoMapper memoMapper;

    public HelloController(MemoMapper memoMapper) {
        this.memoMapper = memoMapper;
    }

    @GetMapping("/")
    public String index(Model model) {
        // 1. DBから最新の文字を引っ張ってくる
        String latestText = memoMapper.findLatest();
        if (latestText == null) {
            latestText = "まだデータはないで";
        }

        // 2. HTML（Thymeleaf）に「latestText」という名前でデータを送り届ける
        model.addAttribute("latestText", latestText);

        return "index"; // templates/index.html を開く
    }

    @PostMapping("/save")
    public String save(@RequestParam("text") String text) {
        memoMapper.insert(text);
        return "redirect:/"; // 保存したら、データの入ったトップ画面に引き戻す
    }

    @GetMapping("/show")
    @ResponseBody
    public String show() {
        String latestText = memoMapper.findLatest();
        if (latestText == null) {
            return "まだDBは空っぽやで";
        }
        return "DBから取り出した最新データ：「" + latestText + "」";
    }
}