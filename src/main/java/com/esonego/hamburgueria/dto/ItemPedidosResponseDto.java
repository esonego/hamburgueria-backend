package com.esonego.hamburgueria.dto;

import com.esonego.hamburgueria.model.BebidasModel;
import com.esonego.hamburgueria.model.LanchesModel;
import com.esonego.hamburgueria.model.PedidosModel;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class ItemPedidosResponseDto {

    private Integer id;
    private PedidosModel pedido;
    private LanchesModel lanche;
    private BebidasModel bebida;
    private Integer quantidade;
    private BigDecimal precoUnitario;
    private List<ItemPedidoAdicionalDto> adicionais;

    public BigDecimal getValorTotal() {
        if (precoUnitario == null || quantidade == null) {
            return null;
        }
        BigDecimal unitario = precoUnitario;
        if (adicionais != null) {
            for (ItemPedidoAdicionalDto adicional : adicionais) {
                unitario = unitario.add(adicional.getPrecoUnitario());
            }
        }
        return unitario.multiply(BigDecimal.valueOf(quantidade));
    }

    public BigDecimal getValorAtual() {
        return getValorTotal();
    }
}
