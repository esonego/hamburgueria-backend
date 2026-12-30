package com.esonego.hamburgueria.dto;

import com.esonego.hamburgueria.model.LanchesModel;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IngredientesResponseDto {

    private Integer id;
    private LanchesModel lanche;
    private String ingredientes;
}