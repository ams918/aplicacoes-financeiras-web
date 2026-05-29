package com.financeiro.service;

import com.financeiro.domain.entity.AplicacaoFinanceira;
import com.financeiro.domain.repository.AplicacaoFinanceiraRepository;
import com.financeiro.dto.RendaVariavelDTO;
import com.financeiro.exception.BusinessException;
import com.financeiro.exception.EntityNotFoundException;
import com.financeiro.mapper.RendaVariavelMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class RendaVariavelService {

    private final AplicacaoFinanceiraRepository repository;
    private final RendaVariavelMapper mapper;

    public Page<RendaVariavelDTO> consultar(String cpfCnpj, Pageable pageable) {
        return repository.findByPessoaCpfCnpjAndTipoAplicacao(cpfCnpj, "RENDA_VARIAVEL", pageable)
                .map(mapper::toDto);
    }

    @Transactional
    public void bloquear(String numeroFundo, BigDecimal valor) {
        AplicacaoFinanceira aplicacao = repository.findByCoCertificado(numeroFundo)
                .orElseThrow(() -> new EntityNotFoundException("Fundo não encontrado"));

        if (aplicacao.getSaldo().compareTo(valor) < 0) {
            throw new BusinessException("Saldo insuficiente para bloqueio");
        }

        aplicacao.setSaldo(aplicacao.getSaldo().subtract(valor));
        aplicacao.getContaCorrente().setSaldoBloqueado(aplicacao.getContaCorrente().getSaldoBloqueado().add(valor));
        repository.save(aplicacao);
    }

    @Transactional
    public void desbloquear(String numeroFundo, BigDecimal valor) {
        AplicacaoFinanceira aplicacao = repository.findByCoCertificado(numeroFundo)
                .orElseThrow(() -> new EntityNotFoundException("Fundo não encontrado"));

        if (aplicacao.getContaCorrente().getSaldoBloqueado().compareTo(valor) < 0) {
            throw new BusinessException("Valor de desbloqueio superior ao saldo bloqueado");
        }

        aplicacao.setSaldo(aplicacao.getSaldo().add(valor));
        aplicacao.getContaCorrente().setSaldoBloqueado(aplicacao.getContaCorrente().getSaldoBloqueado().subtract(valor));
        repository.save(aplicacao);
    }
}
