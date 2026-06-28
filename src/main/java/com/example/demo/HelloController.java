package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // Modelのインポート
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping; // PostMappingのインポート
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {

    private final MemoMapper memoMapper;

    public HelloController(MemoMapper memoMapper) {
        this.memoMapper = memoMapper;
    }

    // 1画面で最新データを渡すトップ画面
    @GetMapping("/")
    public String index(Model model) {
        String latestText = memoMapper.findLatest();
        if (latestText == null) {
            latestText = "まだデータはないで";
        }
        model.addAttribute("latestText", latestText);
        return "index";
    }

    // 安全なPOST送信で保存
    @PostMapping("/save")
    public String save(@RequestParam("text") String text) {
        memoMapper.insert(text);
        return "redirect:/";
    }

    // 実験用の部屋（残しておいてOK）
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