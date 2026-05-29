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
@Table(name = "tb_aplicacao_financeira")
public class AplicacaoFinanceira {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nu_aplicacao")
    private Integer id;

    @Column(name = "tp_aplicacao", length = 20, nullable = false)
    private String tipoAplicacao;

    @Column(name = "descricao", nullable = false, length = 40)
    private String descricao;

    @Column(name = "co_certificado", unique = true, length = 15)
    private String coCertificado;

    @Column(name = "saldo", nullable = false, precision = 19, scale = 2)
    private BigDecimal saldo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nu_pessoa", nullable = false)
    private Pessoa pessoa;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
        @JoinColumn(name = "nu_agencia", referencedColumnName = "nu_agencia", nullable = false),
        @JoinColumn(name = "nu_operacao", referencedColumnName = "nu_operacao", nullable = false),
        @JoinColumn(name = "nu_conta", referencedColumnName = "nu_conta", nullable = false),
        @JoinColumn(name = "nu_dv", referencedColumnName = "nu_dv", nullable = false)
    })
    private ContaCorrente contaCorrente;

    @Column(name = "dt_cadastro", nullable = false, updatable = false)
    private LocalDate dataCadastro;

    @Column(name = "dt_vencimento")
    private LocalDate dataVencimento;

}
