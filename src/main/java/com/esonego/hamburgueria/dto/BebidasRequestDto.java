package com.esonego.hamburgueria.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class BebidasRequestDto {

    @NotBlank(message = "Campo nome precisa estar preenchido.")
    private String nome;

    @NotNull(message = "Campo preço de venda precisa estar preenchido.")
    private BigDecimal precoVenda;

    @NotNull(message = "Campo preço de custo precisa estar preenchido.")
    private BigDecimal precoCusto;
}