package com.financeiro.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tb_previdencia")
public class Previdencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nu_previdencia")
    private Integer codigo;

    @Column(name = "ds_previdencia", nullable = false)
    private String descricao;

    @Column(name = "dt_vencimento", nullable = false)
    private LocalDate dataVencimento;
}
