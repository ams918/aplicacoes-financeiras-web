package com.financeiro.domain.repository;

import com.financeiro.domain.entity.Banco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BancoRepository extends JpaRepository<Banco, Integer> {
    Optional<Banco> findByCnpj(String cnpj);
}
