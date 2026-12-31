package com.esonego.hamburgueria.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "item_pedidos")
@Getter
@Setter
public class ItemPedidosModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "pedido_id", nullable = false)
    private PedidosModel pedido;

    @ManyToOne
    @JoinColumn(name = "lanche_id")
    private LanchesModel lanche;

    @ManyToOne
    @JoinColumn(name = "bebida_id")
    private BebidasModel bebida;

    @Column(nullable = false)
    private Integer quantidade = 1;

    @Column(name = "preco_unitario", nullable = false, precision = 38, scale = 2)
    private BigDecimal precoUnitario;

    @OneToMany(mappedBy = "itemPedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemPedidoAdicionaisModel> adicionais = new ArrayList<>();
}
