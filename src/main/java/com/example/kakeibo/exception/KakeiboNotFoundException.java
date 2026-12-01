package com.example.kakeibo.exception;

public class KakeiboNotFoundException extends RuntimeException {
    public KakeiboNotFoundException(long id) {
        super("指定されたIDの家計簿データが見つかりません" + id);
    }
}
