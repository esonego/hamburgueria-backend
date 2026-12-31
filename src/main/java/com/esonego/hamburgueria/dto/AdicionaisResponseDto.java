package com.esonego.hamburgueria.dto;

import com.esonego.hamburgueria.model.LanchesModel;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class AdicionaisResponseDto {

    private Integer id;
    private String nome;
    private BigDecimal preco;
    private LanchesModel lanche;
}
