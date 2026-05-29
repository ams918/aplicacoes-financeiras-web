package com.financeiro.domain.converter;

import com.financeiro.domain.enums.SituacaoTituloEnum;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class SituacaoTituloEnumConverter implements AttributeConverter<SituacaoTituloEnum, Integer> {

    @Override
    public Integer convertToDatabaseColumn(SituacaoTituloEnum situacao) {
        return situacao != null ? situacao.getCodigo() : null;
    }

    @Override
    public SituacaoTituloEnum convertToEntityAttribute(Integer codigo) {
        return codigo != null ? SituacaoTituloEnum.fromCodigo(codigo) : null;
    }
}
