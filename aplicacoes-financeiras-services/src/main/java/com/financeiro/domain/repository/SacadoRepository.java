package com.financeiro.domain.repository;

import com.financeiro.domain.entity.Sacado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SacadoRepository extends JpaRepository<Sacado, Integer> {
    Optional<Sacado> findByPessoaCpfCnpj(String cpfCnpj);
}
