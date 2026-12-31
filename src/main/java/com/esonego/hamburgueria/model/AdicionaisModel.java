package com.esonego.hamburgueria.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "adicionais")
@Getter
@Setter
public class AdicionaisModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, precision = 38, scale = 2)
    private BigDecimal preco;

    @ManyToOne
    @JoinColumn(name = "lanche_id")
    private LanchesModel lanche;
}
