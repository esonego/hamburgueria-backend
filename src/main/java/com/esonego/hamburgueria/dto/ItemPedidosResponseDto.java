package com.esonego.hamburgueria.dto;

import com.esonego.hamburgueria.model.BebidasModel;
import com.esonego.hamburgueria.model.LanchesModel;
import com.esonego.hamburgueria.model.PedidosModel;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ItemPedidosResponseDto {

    private Integer id;

    private PedidosModel pedido;
    private LanchesModel lanche;
    private BebidasModel bebida;

    public BigDecimal getValorAtual() {
        if (lanche == null || bebida == null || lanche.getPrecoVenda() == null || bebida.getPrecoVenda() == null) {
            return null;
        }
        return lanche.getPrecoVenda().add(bebida.getPrecoVenda());
    }
}