package com.esonego.hamburgueria.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "item_pedido_adicionais", uniqueConstraints = @UniqueConstraint(columnNames = {"item_pedido_id", "adicional_id"}))
@Getter
@Setter
public class ItemPedidoAdicionaisModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "item_pedido_id", nullable = false)
    private ItemPedidosModel itemPedido;

    @ManyToOne(optional = false)
    @JoinColumn(name = "adicional_id", nullable = false)
    private AdicionaisModel adicional;

    @Column(name = "preco_unitario", nullable = false, precision = 38, scale = 2)
    private BigDecimal precoUnitario;
}
