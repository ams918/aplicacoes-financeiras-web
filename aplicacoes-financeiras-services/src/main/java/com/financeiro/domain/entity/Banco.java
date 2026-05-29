package com.financeiro.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tb_banco")
public class Banco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nu_banco")
    private Integer id;

    @Column(name="no_banco", length = 50, nullable = false)
    private String nome;

    @Column(name="co_cnpj", length = 14, nullable = false, unique = true)
    private String cnpj;
}
