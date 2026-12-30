package com.esonego.hamburgueria.dto;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Getter
@Setter
public class BebidasResponseDto {

    private Integer id;
    private String nome;
    private BigDecimal precoVenda;
    private BigDecimal precoCusto;

    public BigDecimal getMargemPercentual() {
        if (precoVenda == null || precoVenda.signum() == 0 || precoCusto == null) {
            return null;
        }
        return getLucroUnitario().multiply(BigDecimal.valueOf(100)).divide(precoVenda, 2, RoundingMode.HALF_UP);
    }

    public BigDecimal getLucroUnitario() {
        if (precoVenda == null || precoCusto == null) {
            return null;
        }
        return precoVenda.subtract(precoCusto);
    }
}