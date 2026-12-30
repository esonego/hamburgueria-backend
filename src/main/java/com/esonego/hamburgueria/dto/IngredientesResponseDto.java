package com.esonego.hamburgueria.dto;

import com.esonego.hamburgueria.model.LanchesModel;
import lombok.Getter;
import lombok.Setter;

import java.util.Arrays;
import java.util.List;

@Getter
@Setter
public class IngredientesResponseDto {

    private Integer id;
    private LanchesModel lanche;
    private String ingredientes;

    public List<String> getListaIngredientes() {
        if (ingredientes == null || ingredientes.isBlank()) {
            return List.of();
        }
        return Arrays.stream(ingredientes.split(","))
                .map(String::trim)
                .filter(item -> !item.isEmpty())
                .toList();
    }
}