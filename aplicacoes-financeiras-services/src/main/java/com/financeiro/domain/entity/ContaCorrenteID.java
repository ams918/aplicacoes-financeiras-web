package com.financeiro.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class ContaCorrenteID implements Serializable {

    @Column(name = "nu_agencia", nullable = false, length = 4)
    private Integer agencia;

    @Column(name = "nu_operacao", nullable = false, length = 4)
    private Integer operacao;

    @Column(name = "nu_conta", nullable = false, length = 10)
    private Integer conta;

    @Column(name = "nu_dv", nullable = false, length = 2)
    private Integer dv;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ContaCorrenteID that = (ContaCorrenteID) o;
        return Objects.equals(agencia, that.agencia) && Objects.equals(operacao, that.operacao) && Objects.equals(conta, that.conta) && Objects.equals(dv, that.dv);
    }

    @Override
    public int hashCode() {
        return Objects.hash(agencia, operacao, conta, dv);
    }
}
