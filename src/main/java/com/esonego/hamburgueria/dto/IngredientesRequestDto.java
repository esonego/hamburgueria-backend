package com.esonego.hamburgueria.dto;

import com.esonego.hamburgueria.model.LanchesModel;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IngredientesRequestDto {

    private LanchesModel lanche;
    private String ingredientes;
}