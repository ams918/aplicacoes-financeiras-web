package com.financeiro.mapper;

import com.financeiro.domain.entity.AplicacaoFinanceira;
import com.financeiro.dto.RendaFixaDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface RendaFixaMapper {

    @Mapping(target = "valor", source = "saldo")
    @Mapping(target = "agencia", source = "contaCorrente.id.agencia")
    @Mapping(target = "operacao", source = "contaCorrente.id.operacao")
    @Mapping(target = "conta", source = "contaCorrente.id.conta")
    @Mapping(target = "dv", source = "contaCorrente.id.dv")
    RendaFixaDTO toDto(AplicacaoFinanceira entity);
}
