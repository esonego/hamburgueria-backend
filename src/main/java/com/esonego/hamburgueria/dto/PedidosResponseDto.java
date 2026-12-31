package com.esonego.hamburgueria.dto;

import com.esonego.hamburgueria.model.ClientesModel;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class PedidosResponseDto {

    private Integer id;
    private ClientesModel cliente;
    private Date dataPedido;
    private boolean finalizado;
}
