package com.example.kakeibo.exception.handler;

import com.example.kakeibo.dto.Kakeibo;
import com.example.kakeibo.exception.KakeiboArgumentNotValidException;
import com.example.kakeibo.exception.KakeiboNotFoundException;
import com.example.kakeibo.exception.UserRegistrationException;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    // データが見つからない場合
    @ExceptionHandler(KakeiboNotFoundException.class)
    public String handleKakeiboNotFoundException(KakeiboNotFoundException e, Model model) {
        model.addAttribute("errorMessage", e.getMessage());
        return "error";
    }

    // 入力値エラーの場合
    @ExceptionHandler(KakeiboArgumentNotValidException.class)
    public String handleKakeiboArgumentNotValidException(KakeiboArgumentNotValidException e, Model model) {
        model.addAttribute("errorMessage", e.getMessage());
        model.addAttribute("kakeibo", new Kakeibo());
        return "form";
    }

    @ExceptionHandler(UserRegistrationException.class)
    public ResponseEntity<String> handleUserRegistrationException(UserRegistrationException e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}
