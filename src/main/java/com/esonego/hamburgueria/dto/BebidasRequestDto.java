package com.esonego.hamburgueria.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class BebidasRequestDto {

    private String nome;
    private BigDecimal precoVenda;
    private BigDecimal precoCusto;
}