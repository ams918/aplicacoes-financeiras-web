package com.financeiro.service;

import com.financeiro.domain.entity.AplicacaoFinanceira;
import com.financeiro.domain.repository.AplicacaoFinanceiraRepository;
import com.financeiro.dto.RendaFixaDTO;
import com.financeiro.exception.BusinessException;
import com.financeiro.exception.EntityNotFoundException;
import com.financeiro.mapper.RendaFixaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class RendaFixaService {

    private final AplicacaoFinanceiraRepository repository;
    private final RendaFixaMapper mapper;

    public Page<RendaFixaDTO> consultar(String cpfCnpj, Pageable pageable) {
        return repository.findByPessoaCpfCnpjAndTipoAplicacao(cpfCnpj, "RENDA_FIXA", pageable)
                .map(mapper::toDto);
    }

    @Transactional
    public void bloquear(String coCertificado, BigDecimal valor) {
        AplicacaoFinanceira aplicacao = repository.findByCoCertificado(coCertificado)
                .orElseThrow(() -> new EntityNotFoundException("Aplicação não encontrada"));

        if (aplicacao.getSaldo().compareTo(valor) < 0) {
            throw new BusinessException("Saldo insuficiente para bloqueio");
        }

        aplicacao.setSaldo(aplicacao.getSaldo().subtract(valor));
        // In a real system, we would have a table for blocked values. 
        // For this exercise, I'll just subtract from the balance as a simple "lock".
        // But the ContaCorrente also has saldoBloqueado.
        
        aplicacao.getContaCorrente().setSaldoBloqueado(aplicacao.getContaCorrente().getSaldoBloqueado().add(valor));
        repository.save(aplicacao);
    }

    @Transactional
    public void desbloquear(String coCertificado, BigDecimal valor) {
        AplicacaoFinanceira aplicacao = repository.findByCoCertificado(coCertificado)
                .orElseThrow(() -> new EntityNotFoundException("Aplicação não encontrada"));

        if (aplicacao.getContaCorrente().getSaldoBloqueado().compareTo(valor) < 0) {
            throw new BusinessException("Valor de desbloqueio superior ao saldo bloqueado");
        }

        aplicacao.setSaldo(aplicacao.getSaldo().add(valor));
        aplicacao.getContaCorrente().setSaldoBloqueado(aplicacao.getContaCorrente().getSaldoBloqueado().subtract(valor));
        repository.save(aplicacao);
    }
}
