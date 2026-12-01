package com.example.kakeibo.controller;

import com.example.kakeibo.dto.Kakeibo;
import com.example.kakeibo.service.KakeiboService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/kakeibo")
public class KakeiboController {
    private final KakeiboService kakeiboService;

    public KakeiboController(KakeiboService kakeiboService) {
        this.kakeiboService = kakeiboService;
    }

    @GetMapping
    public ResponseEntity<List<Kakeibo>> findAllKakeibo(){
        List<Kakeibo> kakeibo = kakeiboService.findAll();

        return new ResponseEntity<>(kakeibo, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Kakeibo> save(@RequestBody Kakeibo kakeibo,
                                        UriComponentsBuilder uriBuilder){
        Kakeibo createdKakeibo = kakeiboService.save(kakeibo);

        URI location = uriBuilder.path("/api/kakeibo/{id}").buildAndExpand(createdKakeibo.getId()).toUri();

        return ResponseEntity.created(location).body(createdKakeibo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Kakeibo> findById(@PathVariable long id){
        Kakeibo kakeibo = kakeiboService.findById(id);

        return ResponseEntity.ok(kakeibo);
    }
}
