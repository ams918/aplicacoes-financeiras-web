package com.financeiro.domain.repository;

import com.financeiro.domain.entity.Titulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface TituloRepository extends JpaRepository<Titulo, Integer> {

    @Query("SELECT SUM(t.valorPago) FROM Titulo t WHERE t.cedente.pessoa.cpfCnpj = :cpfCnpj AND t.dataPagto IS NOT NULL")
    BigDecimal sumValorPagoByCedenteCpfCnpj(@Param("cpfCnpj") String cpfCnpj);

    @Query("SELECT COUNT(t) FROM Titulo t WHERE t.cedente.pessoa.cpfCnpj = :cpfCnpj")
    Long countByCedenteCpfCnpj(@Param("cpfCnpj") String cpfCnpj);

    @Query("SELECT SUM(t.valor) FROM Titulo t WHERE t.cedente.pessoa.cpfCnpj = :cpfCnpj")
    BigDecimal sumValorTotalByCedenteCpfCnpj(@Param("cpfCnpj") String cpfCnpj);

    @Query("SELECT SUM(t.valor) FROM Titulo t WHERE t.cedente.pessoa.cpfCnpj = :cpfCnpj AND t.dataProtesto IS NOT NULL")
    BigDecimal sumValorProtestadoByCedenteCpfCnpj(@Param("cpfCnpj") String cpfCnpj);

    @Query("SELECT SUM(t.valor) FROM Titulo t WHERE t.cedente.pessoa.cpfCnpj = :cpfCnpj AND t.dataBaixa IS NOT NULL")
    BigDecimal sumValorBaixadoByCedenteCpfCnpj(@Param("cpfCnpj") String cpfCnpj);

    @Query("SELECT SUM(t.valor) FROM Titulo t WHERE t.cedente.pessoa.cpfCnpj = :cpfCnpj AND t.dataVencimento < CURRENT_DATE AND t.dataPagto IS NULL AND t.dataBaixa IS NULL")
    BigDecimal sumValorVencidoByCedenteCpfCnpj(@Param("cpfCnpj") String cpfCnpj);
}
