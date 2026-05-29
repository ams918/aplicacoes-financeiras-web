package com.financeiro.domain.repository;

import com.financeiro.domain.entity.AplicacaoFinanceira;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AplicacaoFinanceiraRepository extends JpaRepository<AplicacaoFinanceira, Integer> {
    Page<AplicacaoFinanceira> findByPessoaCpfCnpjAndTipoAplicacao(String cpfCnpj, String tipoAplicacao, Pageable pageable);
    Optional<AplicacaoFinanceira> findByCoCertificado(String coCertificado);
}
