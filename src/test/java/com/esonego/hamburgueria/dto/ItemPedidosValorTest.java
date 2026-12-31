package com.esonego.hamburgueria.dto;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ItemPedidosValorTest {

    @Test
    void calculaValorComQuantidadeEAdicionais() {
        ItemPedidosResponseDto dto = new ItemPedidosResponseDto();
        assertNull(dto.getValorTotal());
        dto.setPrecoUnitario(new BigDecimal("20.00"));
        dto.setQuantidade(3);
        ItemPedidoAdicionalDto adicional = new ItemPedidoAdicionalDto();
        adicional.setPrecoUnitario(new BigDecimal("2.50"));
        dto.setAdicionais(List.of(adicional));
        assertEquals(new BigDecimal("67.50"), dto.getValorTotal());
    }
}
