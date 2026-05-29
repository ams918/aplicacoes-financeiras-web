package com.financeiro.domain.repository;

import com.financeiro.domain.entity.Cedente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CedenteRepository extends JpaRepository<Cedente, Integer> {

    @Query("SELECT c FROM Cedente c WHERE c.pessoa.cpfCnpj = :cpfCnpj")
    Optional<Cedente> findByCpfCnpjPessoa(String cpfCnpj);

}
