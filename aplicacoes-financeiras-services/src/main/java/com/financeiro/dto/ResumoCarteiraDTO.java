package com.financeiro.dto;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Builder
public class ResumoCarteiraDTO {
    private String cpfCnpj;
    private String nomeCedente;
    private BigDecimal valorTotalDuplicatas;
    private Long qtdTotalDuplicatas;
    private BigDecimal valorTotalProtestadas;
    private BigDecimal valorTotalBaixadas;
    private BigDecimal valorTotalVencidas;
    private BigDecimal valorTotalPagas;
}
