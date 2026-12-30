package com.esonego.hamburgueria.dto;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class BebidasResponseDto {

    private Integer id;
    private String nome;
    private BigDecimal precoVenda;
    private BigDecimal precoCusto;

    public BigDecimal getLucroUnitario() {
        if (precoVenda == null || precoCusto == null) {
            return null;
        }
        return precoVenda.subtract(precoCusto);
    }
}