package com.esonego.hamburgueria.dto;

import com.esonego.hamburgueria.model.LanchesModel;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class AdicionaisRequestDto {

    @NotBlank(message = "Campo nome precisa estar preenchido.")
    private String nome;

    @NotNull(message = "Campo preço precisa estar preenchido.")
    @DecimalMin(value = "0.00", message = "Preço não pode ser negativo.")
    private BigDecimal preco;

    private LanchesModel lanche;
}
