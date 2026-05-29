package com.financeiro.controller;

import com.financeiro.dto.RendaFixaDTO;
import com.financeiro.service.RendaFixaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/fundos-previdencia")
@RequiredArgsConstructor
public class FundosPrevidenciaController {
    // Endpoints can be added here as needed.
    @GetMapping("/ping")
    public ResponseEntity<String> ping() {
        return ResponseEntity.ok("Fundos Previdencia API is up");
    }
}
