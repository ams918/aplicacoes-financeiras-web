package com.financeiro.service;

import com.financeiro.domain.entity.Cedente;
import com.financeiro.domain.repository.CedenteRepository;
import com.financeiro.domain.repository.TituloRepository;
import com.financeiro.dto.ResumoCarteiraDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;
@Slf4j
@Service
@RequiredArgsConstructor
public class DuplicataService {

    private final TituloRepository tituloRepository;
    private final CedenteRepository cedenteRepository;

    @Transactional(readOnly = true)
    public ResumoCarteiraDTO obterResumoCarteira(String cpfCnpj) {
        Optional<Cedente> cedenteOpt = cedenteRepository.findByCpfCnpjPessoa(cpfCnpj);
        
        String nomeCedente = cedenteOpt.map(c -> c.getPessoa().getNome()).orElse("Nao Encontrado");
        log.info("Resumo da carteira para Cedente: [{} - {}]", cpfCnpj, nomeCedente);

        BigDecimal totalPagas = Optional.ofNullable(tituloRepository.sumValorPagoByCedenteCpfCnpj(cpfCnpj)).orElse(BigDecimal.ZERO);
        Long qtdTotal = Optional.ofNullable(tituloRepository.countByCedenteCpfCnpj(cpfCnpj)).orElse(0L);
        BigDecimal valorTotal = Optional.ofNullable(tituloRepository.sumValorTotalByCedenteCpfCnpj(cpfCnpj)).orElse(BigDecimal.ZERO);
        BigDecimal totalProtestadas = Optional.ofNullable(tituloRepository.sumValorProtestadoByCedenteCpfCnpj(cpfCnpj)).orElse(BigDecimal.ZERO);
        BigDecimal totalBaixadas = Optional.ofNullable(tituloRepository.sumValorBaixadoByCedenteCpfCnpj(cpfCnpj)).orElse(BigDecimal.ZERO);
        BigDecimal totalVencidas = Optional.ofNullable(tituloRepository.sumValorVencidoByCedenteCpfCnpj(cpfCnpj)).orElse(BigDecimal.ZERO);

        return ResumoCarteiraDTO.builder()
                .cpfCnpj(cpfCnpj)
                .nomeCedente(nomeCedente)
                .valorTotalDuplicatas(valorTotal)
                .qtdTotalDuplicatas(qtdTotal)
                .valorTotalProtestadas(totalProtestadas)
                .valorTotalBaixadas(totalBaixadas)
                .valorTotalVencidas(totalVencidas)
                .valorTotalPagas(totalPagas)
                .build();
    }
}
