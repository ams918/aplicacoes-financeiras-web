package com.financeiro.domain.repository;

import com.financeiro.domain.entity.Previdencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrevidenciaRepository extends JpaRepository<Previdencia, Integer> {
}
