package com.financeiro.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tb_fundo_previdencia")
public class FundoPrevidencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nu_fundo_previdencia")
    private Integer nuFundoPrevidencia;

    @Column(name = "nome_fundo_previdencia", nullable = false)
    private String nomeFundoPrevidencia;

    @Column(name = "codigo_certificado", nullable = false, unique = true)
    private String codigoCertificado;

    @Column(name = "vr_contribuicao", nullable = false)
    private BigDecimal vrContribuicao;

    @Column(name = "dt_vencimento", nullable = false)
    private LocalDate dtVencimento;

    @ManyToOne
    @JoinColumn(name = "nu_previdencia", nullable = false)
    private Previdencia previdencia;

    @ManyToOne
    @JoinColumn(name = "nu_pessoa", nullable = false)
    private Pessoa pessoa;

}
