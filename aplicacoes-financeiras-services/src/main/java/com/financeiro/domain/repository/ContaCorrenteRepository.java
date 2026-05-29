package com.financeiro.domain.repository;

import com.financeiro.domain.entity.ContaCorrente;
import com.financeiro.domain.entity.ContaCorrenteID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContaCorrenteRepository extends JpaRepository<ContaCorrente, ContaCorrenteID> {
    Page<ContaCorrente> findByPessoaCpfCnpj(String cpfCnpj, Pageable pageable);
}
