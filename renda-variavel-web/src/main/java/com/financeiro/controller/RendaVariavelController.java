package com.financeiro.controller;

import com.financeiro.dto.RendaVariavelDTO;
import com.financeiro.service.RendaVariavelService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/renda-variavel")
@RequiredArgsConstructor
public class RendaVariavelController {

    private final RendaVariavelService service;

    @GetMapping("/{cpfCnpj}/consultar")
    public ResponseEntity<Map<String, Object>> consultar(
            @PathVariable String cpfCnpj,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int pageSize) {
        
        Page<RendaVariavelDTO> result = service.consultar(cpfCnpj, PageRequest.of(page, pageSize));
        
        Map<String, Object> response = new HashMap<>();
        response.put("fundos", result.getContent());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{cpfCnpj}/bloquear")
    public ResponseEntity<Map<String, Object>> bloquear(
            @PathVariable String cpfCnpj,
            @RequestBody Map<String, Object> body) {
        
        Map<String, Object> dadosBloqueio = (Map<String, Object>) body.get("DadosBloqueio");
        String numeroFundo = (String) dadosBloqueio.get("numeroFundo");
        BigDecimal valor = new BigDecimal(dadosBloqueio.get("valor").toString());
        
        service.bloquear(numeroFundo, valor);
        
        Map<String, Object> confirmacao = new HashMap<>();
        confirmacao.put("notaBloqueio", UUID.randomUUID().toString().substring(0, 8));
        confirmacao.put("valorBloqueado", valor);
        confirmacao.put("status", "BLOQUEADO");
        
        Map<String, Object> response = new HashMap<>();
        response.put("ConfirmacaoBloqueio", confirmacao);
        
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{cpfCnpj}/desbloquear")
    public ResponseEntity<Map<String, Object>> desbloquear(
            @PathVariable String cpfCnpj,
            @RequestBody Map<String, Object> body) {
        
        Map<String, Object> dadosDesBloqueio = (Map<String, Object>) body.get("DadosDesBloqueio");
        String numeroFundo = (String) dadosDesBloqueio.get("numeroFundo");
        BigDecimal valor = new BigDecimal(dadosDesBloqueio.get("valorDesBloqueado").toString());
        String notaBloqueio = (String) dadosDesBloqueio.get("notaBloqueio");
        
        service.desbloquear(numeroFundo, valor);
        
        Map<String, Object> confirmacao = new HashMap<>();
        confirmacao.put("notaDesBloqueio", notaBloqueio);
        confirmacao.put("status", "DESBLOQUEADO");
        
        Map<String, Object> response = new HashMap<>();
        response.put("ConfirmacaoDesBloqueio", confirmacao);
        
        return ResponseEntity.ok(response);
    }
}
