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
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private ClientesModel cliente;

    @Column(name = "data_pedido")
    private Date dataPedido;

    @Column(nullable = false)
    private boolean finalizado = false;
}
