package com.financeiro.mapper;

import com.financeiro.domain.entity.ContaCorrente;
import com.financeiro.dto.ContaDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.math.BigDecimal;

@Mapper(componentModel = "spring")
public interface ContaMapper {

    @Mapping(target = "agencia", source = "id.agencia")
    @Mapping(target = "operacao", source = "id.operacao")
    @Mapping(target = "conta", source = "id.conta")
    @Mapping(target = "dv", source = "id.dv")
    @Mapping(target = "saldoDisponivel", expression = "java(entity.getSaldo().subtract(entity.getSaldoBloqueado()))")
    @Mapping(target = "situacao", source = "statusAtivo", qualifiedByName = "mapStatus")
    ContaDTO toDto(ContaCorrente entity);

    @Named("mapStatus")
    default String mapStatus(Boolean statusAtivo) {
        if (statusAtivo == null) return null;
        return statusAtivo ? "ATIVA" : "ENCERRADA";
    }
}
