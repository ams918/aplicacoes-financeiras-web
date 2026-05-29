package com.financeiro.domain.repository;

import com.financeiro.domain.entity.FundoPrevidencia;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FundoPrevidenciaRepository extends JpaRepository<FundoPrevidencia, Integer> {
    Page<FundoPrevidencia> findByPessoaCpfCnpj(String cpfCnpj, Pageable pageable);
    Optional<FundoPrevidencia> findByCodigoCertificado(String codigoCertificado);
}
