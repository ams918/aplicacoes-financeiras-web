package com.financeiro.domain.entity;

import com.financeiro.domain.converter.SituacaoTituloEnumConverter;
import com.financeiro.domain.enums.SituacaoTituloEnum;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = {"id", "coNossoNumero"})
@Entity
@Table(name = "tb_titulo")
public class Titulo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="nu_titulo")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nu_sacado", nullable = false)
    private Sacado sacado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nu_cedente", nullable = false)
    private Cedente cedente;

    @Column(name="no_nossonumero", length = 48, unique = true, nullable = false)
    private String coNossoNumero;

    @Column(name = "dt_emissao", nullable = false)
    private LocalDate dataEmissao;

    @Column(name = "dt_vencimento", nullable = false)
    private LocalDate dataVencimento;

    @Column(name = "dt_pagto")
    private LocalDate dataPagto;

    @Column(name = "dt_protesto")
    private LocalDate dataProtesto;

    @Column(name = "dt_baixa")
    private LocalDate dataBaixa;

    @Convert(converter = SituacaoTituloEnumConverter.class)
    @Column(name="st_titulo", nullable = false)
    private SituacaoTituloEnum situacao;

    @Column(name = "valor", nullable = false)
    private BigDecimal valor = BigDecimal.ZERO;

    @Column(name = "valor_pago", nullable = false)
    private BigDecimal valorPago = BigDecimal.ZERO;

}
