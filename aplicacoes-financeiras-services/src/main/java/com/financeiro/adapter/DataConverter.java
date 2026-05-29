package com.financeiro.adapter;

import com.financeiro.dto.ContaCorrenteResponseDTO;
import com.financeiro.dto.ConsultaSaldoResponse;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class DataConverter {

    public List<ConsultaSaldoResponse> dataConverter(List<ContaCorrenteResponseDTO> responseDTOs) {
        if (responseDTOs == null) {
            return List.of();
        }
        return responseDTOs.stream()
                .map(dto -> ConsultaSaldoResponse.builder()
                        .agencia(dto.getAgencia())
                        .operacao(dto.getOperacao())
                        .conta(dto.getConta())
                        .dv(dto.getDv())
                        .saldoDisponivel(dto.getSaldoDisponivel())
                        .build())
                .collect(Collectors.toList());
    }
}
