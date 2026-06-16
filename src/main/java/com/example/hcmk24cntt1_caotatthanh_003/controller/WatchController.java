package com.example.hcmk24cntt1_caotatthanh_003.controller;

import com.example.hcmk24cntt1_caotatthanh_003.entity.Watch;
import com.example.hcmk24cntt1_caotatthanh_003.service.WatchService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/watch")
public class WatchController {
    @GetMapping
    public ResponseEntity<Watch> getAllWatch(){
        return ResponseEntity.ok().body(WatchService.getAll());
    }
}
