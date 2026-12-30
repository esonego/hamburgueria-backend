package com.esonego.hamburgueria.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name = "pedidos")
@Getter
@Setter
public class PedidosModel {

    @Id
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private ClientesModel cliente;

    @Column(name = "data_pedido")
    private Date dataPedido;
}
