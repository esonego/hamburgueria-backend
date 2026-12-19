package com.esonego.hamburgueria.dto;

import com.esonego.hamburgueria.model.LanchesModel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IngredientesRequestDto {

    @NotNull(message = "Campo lanche precisa estar preenchido.")
    private LanchesModel lanche;

    @NotBlank(message = "Campo ingredientes precisa estar preenchido.")
    private String ingredientes;
}