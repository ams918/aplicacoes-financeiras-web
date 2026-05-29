package com.financeiro.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fundos-capitalizacao")
@RequiredArgsConstructor
public class FundosCapitalizacaoController {
    @GetMapping("/ping")
    public ResponseEntity<String> ping() {
        return ResponseEntity.ok("Fundos Capitalizacao API is up");
    }
}
