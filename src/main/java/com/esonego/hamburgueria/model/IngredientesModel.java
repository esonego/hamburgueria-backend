package com.esonego.hamburgueria.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "ingredientes")
@Getter
@Setter
public class IngredientesModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "lanche_id", nullable = false)
    private LanchesModel lanche;

    @Column(nullable = false)
    private String ingredientes;
}