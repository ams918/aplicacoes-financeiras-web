package com.financeiro.domain.entity;

import com.financeiro.domain.enums.TipoPessoaEnum;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = {"id", "nome", "cpfCnpj"})
@Entity
@Table(name = "tb_pessoa")
public class Pessoa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nu_pessoa")
    private Integer id;

    @Column(name="no_pessoa", length = 50, nullable = false)
    private String nome;

    @Column(name="co_cpfcnpj", length = 14, nullable = false, unique = true)
    private String cpfCnpj;

    @Enumerated(EnumType.ORDINAL)
    @Column(name="tipo_pessoa", nullable = false)
    private TipoPessoaEnum tipoPessoa;

    @Column(name="dt_nascimento", nullable = false)
    private LocalDate dtaNascimento;
}
