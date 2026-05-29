package com.financeiro.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RendaFixaDTO {
    private String coCertificado;
    private String descricao;
    private BigDecimal valor;
    private String agencia;
    private String operacao;
    private String conta;
    private String dv;
}
