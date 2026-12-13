package com.esonego.hamburgueria.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "item_pedidos")
@Getter
@Setter
public class ItemPedidosModel {

    @Id
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "pedido_id", nullable = false)
    private PedidosModel pedido;

    @ManyToOne
    @JoinColumn(name = "lanche_id", nullable = false)
    private LanchesModel lanche;

    @ManyToOne
    @JoinColumn(name = "bebida_id", nullable = false)
    private BebidasModel bebida;
}