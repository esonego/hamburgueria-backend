package com.esonego.hamburgueria.dto;

import com.esonego.hamburgueria.model.BebidasModel;
import com.esonego.hamburgueria.model.LanchesModel;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ItemPedidosValorTest {

    @Test
    void calculaValorAtualDosProdutos() {
        ItemPedidosResponseDto dto = new ItemPedidosResponseDto();
        assertNull(dto.getValorAtual());
        LanchesModel lanche = new LanchesModel();
        lanche.setPrecoVenda(new BigDecimal("20.00"));
        BebidasModel bebida = new BebidasModel();
        bebida.setPrecoVenda(new BigDecimal("8.50"));
        dto.setLanche(lanche);
        dto.setBebida(bebida);
        assertEquals(new BigDecimal("28.50"), dto.getValorAtual());
    }
}
