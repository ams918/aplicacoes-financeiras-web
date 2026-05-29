package com.financeiro.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RendaVariavelDTO {
    private String numeroFundo;
    private String descricao;
    private BigDecimal saldo;
    private String agencia;
    private String operacao;
    private String conta;
    private String dv;
    private LocalDate dataVencimento;
}
