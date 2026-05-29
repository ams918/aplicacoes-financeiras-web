package com.financeiro.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tb_cedente")
public class Cedente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nu_cedente")
    private Integer id;

    @Column(name="nome", length = 12, unique = true, nullable = false)
    private String coCedente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="nu_pessoa", nullable = false)
    private Pessoa pessoa;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "tb_cedente_sacado",
            joinColumns = @JoinColumn(name = "nu_cedente"),
            inverseJoinColumns = @JoinColumn(name = "nu_sacado")
    )
    private List<Sacado> sacado;

    @OneToMany(mappedBy = "cedente", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Titulo> titulos;

    @Column(name = "status", nullable = false)
    private Boolean ativo;
}
