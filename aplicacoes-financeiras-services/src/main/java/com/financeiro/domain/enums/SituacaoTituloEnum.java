package com.financeiro.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SituacaoTituloEnum {
    ABERTO(1, "Aberto"),
    PAGO(2, "Pago"),
    PROTESTADO(3, "Protestado"),
    BAIXADO(4, "Baixado"),
    VENCIDO(5, "Vencido");

    private final Integer codigo;
    private final String descricao;

    public static SituacaoTituloEnum fromCodigo(Integer codigo) {
        for (SituacaoTituloEnum situacao : SituacaoTituloEnum.values()) {
            if (situacao.getCodigo().equals(codigo)) {
                return situacao;
            }
        }
        throw new IllegalArgumentException("Código de situação inválido: " + codigo);
    }
}
