package com.financeiro.controller;

import com.financeiro.domain.entity.ContaCorrenteID;
import com.financeiro.dto.ContaDTO;
import com.financeiro.service.ContaService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/contas")
@RequiredArgsConstructor
public class ContaController {

    private final ContaService service;

    @GetMapping("/{cpfCnpj}/consultar")
    public ResponseEntity<Map<String, Object>> consultar(
            @PathVariable String cpfCnpj,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int pageSize) {
        
        Page<ContaDTO> result = service.consultar(cpfCnpj, PageRequest.of(page, pageSize));
        result.getTotalElements();
        result.getTotalPages();

        Collections.singletonMap("total", result.getTotalElements());
        Map<String, Object> response = new HashMap<>();
        response.put("contas", result.getContent());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{cpfCnpj}/bloquear")
    public ResponseEntity<Map<String, Object>> bloquear(
            @PathVariable String cpfCnpj,
            @RequestBody Map<String, Object> body) {
        
        Map<String, Object> dadosBloqueio = (Map<String, Object>) body.get("DadosBloqueio");
        Integer agencia = Integer.valueOf(dadosBloqueio.get("agencia").toString());
        Integer operacao = Integer.valueOf(dadosBloqueio.get("operacao").toString());
        Integer conta = Integer.valueOf(dadosBloqueio.get("conta").toString());
        Integer dv = Integer.valueOf(dadosBloqueio.get("dv").toString());
        BigDecimal valor = new BigDecimal(dadosBloqueio.get("valor").toString());
        
        ContaCorrenteID id = new ContaCorrenteID(agencia, operacao, conta, dv);
        service.bloquear(id, valor);
        
        Map<String, Object> confirmacao = new HashMap<>();
        confirmacao.put("agencia", String.format("%04d", agencia));
        confirmacao.put("operacao", String.format("%04d", operacao));
        confirmacao.put("conta", String.format("%08d", conta));
        confirmacao.put("dv", String.format("%02d", dv));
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
        Integer agencia = Integer.valueOf(dadosDesBloqueio.get("agencia").toString());
        Integer operacao = Integer.valueOf(dadosDesBloqueio.get("operacao").toString());
        Integer conta = Integer.valueOf(dadosDesBloqueio.get("conta").toString());
        Integer dv = Integer.valueOf(dadosDesBloqueio.get("dv").toString());
        BigDecimal valor = new BigDecimal(dadosDesBloqueio.get("valorDesBloqueado").toString());
        
        ContaCorrenteID id = new ContaCorrenteID(agencia, operacao, conta, dv);
        service.desbloquear(id, valor);
        
        Map<String, Object> confirmacao = new HashMap<>();
        confirmacao.put("agencia", String.format("%04d", agencia));
        confirmacao.put("operacao", String.format("%04d", operacao));
        confirmacao.put("conta", String.format("%08d", conta));
        confirmacao.put("dv", String.format("%02d", dv));
        confirmacao.put("status", "DESBLOQUEADO");
        
        Map<String, Object> response = new HashMap<>();
        response.put("ConfirmacaoDesBloqueio", confirmacao);
        
        return ResponseEntity.ok(response);
    }
}
