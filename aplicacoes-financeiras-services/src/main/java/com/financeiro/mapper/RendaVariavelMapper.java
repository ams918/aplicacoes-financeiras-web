package com.financeiro.mapper;

import com.financeiro.domain.entity.AplicacaoFinanceira;
import com.financeiro.dto.RendaVariavelDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RendaVariavelMapper {

    @Mapping(target = "numeroFundo", source = "id")
    @Mapping(target = "saldo", source = "saldo")
    @Mapping(target = "agencia", source = "contaCorrente.id.agencia")
    @Mapping(target = "operacao", source = "contaCorrente.id.operacao")
    @Mapping(target = "conta", source = "contaCorrente.id.conta")
    @Mapping(target = "dv", source = "contaCorrente.id.dv")
    RendaVariavelDTO toDto(AplicacaoFinanceira entity);
}
