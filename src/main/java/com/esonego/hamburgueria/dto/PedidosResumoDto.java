package com.esonego.hamburgueria.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class PedidosResumoDto {

    private PedidosResponseDto pedido;
    private List<ItemPedidosResponseDto> itens;
    private BigDecimal totalPedido;

    public BigDecimal getTotalAtual() {
        return totalPedido;
    }
}
