package com.esonego.hamburgueria.dto;

import com.esonego.hamburgueria.model.BebidasModel;
import com.esonego.hamburgueria.model.LanchesModel;
import com.esonego.hamburgueria.model.PedidosModel;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ItemPedidosResponseDto {

    private Integer id;

    private PedidosModel pedido;
    private LanchesModel lanche;
    private BebidasModel bebida;
}