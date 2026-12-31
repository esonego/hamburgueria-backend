package com.esonego.hamburgueria.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ItemPedidoAdicionalDto {

    private Integer id;
    private String nome;
    private BigDecimal precoUnitario;
}
