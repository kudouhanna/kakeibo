package com.example.kakeibo.controller;

import com.example.kakeibo.dto.Kakeibo;
import com.example.kakeibo.service.KakeiboService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/kakeibo")
public class KakeiboController {
    private final KakeiboService kakeiboService;

    public KakeiboController(KakeiboService kakeiboService) {
        this.kakeiboService = kakeiboService;
    }

    // 1. 一覧＆新規登録画面の表示
    @GetMapping
    public String findAllKakeibo(Model model) {
        model.addAttribute("kakeiboList", kakeiboService.findAll());
        model.addAttribute("kakeibo", new Kakeibo());
        return "index"; // index.html を表示
    }

    // 2. 新規登録の実行
    @PostMapping("/save")
    public String save(@ModelAttribute Kakeibo kakeibo) {
        kakeiboService.save(kakeibo);
        return "redirect:/kakeibo";
    }

    // 3. 編集画面の表示（元のデータをフォームに入れた状態で開く）
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable long id, Model model) {
        Kakeibo kakeibo = kakeiboService.findById(id);
        model.addAttribute("kakeibo", kakeibo);
        return "edit"; // edit.html を表示
    }

    // 4. 更新の実行
    @PostMapping("/{id}/update")
    public String update(@PathVariable long id, @ModelAttribute Kakeibo kakeibo) {
        kakeiboService.update(kakeibo, id);
        return "redirect:/kakeibo";
    }

    // 5. 削除の実行
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable long id) {
        kakeiboService.delete(id);
        return "redirect:/kakeibo";
    }
}
