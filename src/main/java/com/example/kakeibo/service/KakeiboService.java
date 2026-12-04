package com.example.kakeibo.service;

import com.example.kakeibo.dto.Kakeibo;
import com.example.kakeibo.exception.KakeiboArgumentNotValidException;
import com.example.kakeibo.exception.KakeiboNotFoundException;
import com.example.kakeibo.repository.KakeiboRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class KakeiboService {
    private final KakeiboRepository kakeiboRepository;

    public KakeiboService(KakeiboRepository kakeiboRepository) {
        this.kakeiboRepository = kakeiboRepository;
    }
    public List<Kakeibo> findAll() {
        return kakeiboRepository.findAll();
    }

    public Kakeibo save(Kakeibo kakeibo){
//        titleが空の場合のバリデーション
        if(kakeibo.getTitle() == null || kakeibo.getTitle().isBlank()){
            throw new KakeiboArgumentNotValidException("title is empty");
        }

//        amount が0以下の場合のバリデーション
        if(kakeibo.getAmount() <= 0){
            throw new KakeiboArgumentNotValidException("Amount is invalid");
        }

//        dateが未入力(null)の場合のバリデーション
        if (kakeibo.getDate() == null) {
            throw new KakeiboArgumentNotValidException("Date is invalid");
        }

//        categoryが空の場合のバリデーション
        if (kakeibo.getCategory() == null || kakeibo.getCategory().isBlank()) {
            throw new KakeiboArgumentNotValidException("Category is invalid");
        }

//        memoが500文字を超えている場合のバリデーション
        if (kakeibo.getMemo() != null && kakeibo.getMemo().length() > 500) {
            throw new KakeiboArgumentNotValidException("Memo is too long");
        }

//        typeが収入または支出以外の場合のバリデーション
        String type = kakeibo.getType();
        if (type == null || (!type.equals("収入") && !type.equals("支出"))) {
            throw new KakeiboArgumentNotValidException("Type is invalid");
        }


        kakeiboRepository.insert(kakeibo);
        return kakeibo;
    }

    public Kakeibo findById(long id){
        Kakeibo kakeibo = kakeiboRepository.findById(id);

        if(kakeibo == null){
            throw new KakeiboNotFoundException(id);
        }
        return kakeibo;
    }

    public boolean delete(long id){
        if (!kakeiboRepository.delete(id)){
            throw new KakeiboNotFoundException(id);
        }
        return true;
    }

    @Transactional
    public Kakeibo update(Kakeibo kakeibo, long id) {
//        titleが空の場合のバリデーション
        if(kakeibo.getTitle() == null || kakeibo.getTitle().isBlank()){
            throw new KakeiboArgumentNotValidException("title is empty");
        }

//        amount が0以下の場合のバリデーション
        if(kakeibo.getAmount() <= 0){
            throw new KakeiboArgumentNotValidException("Amount is invalid");
        }

//        dateが未入力(null)の場合のバリデーション
        if (kakeibo.getDate() == null) {
            throw new KakeiboArgumentNotValidException("Date is invalid");
        }

//        categoryが空の場合のバリデーション
        if (kakeibo.getCategory() == null || kakeibo.getCategory().isBlank()) {
            throw new KakeiboArgumentNotValidException("Category is invalid");
        }

//        memoが500文字を超えている場合のバリデーション
        if (kakeibo.getMemo() != null && kakeibo.getMemo().length() > 500) {
            throw new KakeiboArgumentNotValidException("Memo is too long");
        }

//        typeが収入または支出以外の場合のバリデーション
        String type = kakeibo.getType();
        if (type == null || (!type.equals("収入") && !type.equals("支出"))) {
            throw new KakeiboArgumentNotValidException("Type is invalid");
        }

//        指定されたIDが存在しない場合のバリデーション
        Kakeibo targetKakeibo = kakeiboRepository.findById(id);
        if (targetKakeibo == null) {
            throw new KakeiboNotFoundException(id);
        }

        kakeibo.setId(id);
        kakeibo.setCreatedAt(targetKakeibo.getCreatedAt());
        kakeiboRepository.update(kakeibo);
        return kakeibo;
    }
}
