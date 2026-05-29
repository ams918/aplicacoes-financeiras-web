package com.financeiro.service;

import com.financeiro.dto.AccountListResponseDTO;
import com.financeiro.dto.ContaCorrenteResponseDTO;
import com.financeiro.dto.ConsultaSaldoResponse;
import com.financeiro.adapter.DataConverter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountWebClientService {

    private final WebClient.Builder webClientBuilder;
    private final DataConverter dataConverter;

    public List<ConsultaSaldoResponse> consultarContas(String cpfCnpj) {
        WebClient webClient = webClientBuilder.baseUrl("http://localhost:8083").build();

        return webClient.get()
                .uri("/api/contas/{cpfCnpj}/consultar", cpfCnpj)
                .retrieve()
                .bodyToMono(AccountListResponseDTO.class)
                .map(response -> dataConverter.dataConverter(response.getContas()))
                .block();
    }
}
