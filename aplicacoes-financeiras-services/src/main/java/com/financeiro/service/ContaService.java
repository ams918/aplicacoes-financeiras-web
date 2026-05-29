package com.financeiro.service;

import com.financeiro.domain.entity.ContaCorrente;
import com.financeiro.domain.entity.ContaCorrenteID;
import com.financeiro.domain.repository.ContaCorrenteRepository;
import com.financeiro.dto.ContaDTO;
import com.financeiro.exception.BusinessException;
import com.financeiro.exception.EntityNotFoundException;
import com.financeiro.mapper.ContaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ContaService {

    private final ContaCorrenteRepository repository;
    private final ContaMapper mapper;

    public Page<ContaDTO> consultar(String cpfCnpj, Pageable pageable) {
        return repository.findByPessoaCpfCnpj(cpfCnpj, pageable)
                .map(mapper::toDto);
    }

    @Transactional
    public void bloquear(ContaCorrenteID id, BigDecimal valor) {
        ContaCorrente conta = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Conta não encontrada"));

        BigDecimal saldoDisponivel = conta.getSaldo().subtract(conta.getSaldoBloqueado());
        if (saldoDisponivel.compareTo(valor) < 0) {
            throw new BusinessException("Saldo disponível insuficiente para bloqueio");
        }

        conta.setSaldoBloqueado(conta.getSaldoBloqueado().add(valor));
        repository.save(conta);
    }

    @Transactional
    public void desbloquear(ContaCorrenteID id, BigDecimal valor) {
        ContaCorrente conta = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Conta não encontrada"));

        if (conta.getSaldoBloqueado().compareTo(valor) < 0) {
            throw new BusinessException("Valor de desbloqueio superior ao saldo bloqueado");
        }

        conta.setSaldoBloqueado(conta.getSaldoBloqueado().subtract(valor));
        repository.save(conta);
    }
}
