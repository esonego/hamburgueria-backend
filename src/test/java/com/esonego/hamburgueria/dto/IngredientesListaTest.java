package com.esonego.hamburgueria.dto;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IngredientesListaTest {

    @Test
    void apresentaIngredientesSeparadosPorVirgula() {
        IngredientesResponseDto dto = new IngredientesResponseDto();
        assertEquals(List.of(), dto.getListaIngredientes());
        dto.setIngredientes("Queijo, tomate, , cebola ");
        assertEquals(List.of("Queijo", "tomate", "cebola"), dto.getListaIngredientes());
        assertEquals("Queijo, tomate, , cebola ", dto.getIngredientes());
    }
}
