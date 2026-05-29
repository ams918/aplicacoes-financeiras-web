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
@Table(name = "tb_conta_corrente")
public class ContaCorrente {

    @EmbeddedId
    private ContaCorrenteID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "nu_pessoa", nullable = false)
    private Pessoa pessoa;

    @Column(name = "vr_saldo", nullable = false)
    private BigDecimal saldo = BigDecimal.ZERO;

    @Column(name = "vr_saldo_bloqueado", nullable = false)
    private BigDecimal saldoBloqueado = BigDecimal.ZERO;

    @Column(name = "status", nullable = false)
    private Boolean statusAtivo;

    @Column(name = "dt_abertura", nullable = false)
    private LocalDate dataAbertura;

    @Column(name = "dt_encerramento")
    private LocalDate dataEncerramento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nu_banco")
    private Banco banco;
}
