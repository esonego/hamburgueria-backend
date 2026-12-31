package com.esonego.hamburgueria.dto;

import com.esonego.hamburgueria.model.BebidasModel;
import com.esonego.hamburgueria.model.LanchesModel;
import com.esonego.hamburgueria.model.PedidosModel;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ItemPedidosRequestDto {

    private PedidosModel pedido;
    private LanchesModel lanche;
    private BebidasModel bebida;

    @Min(value = 1, message = "Quantidade deve ser maior que zero.")
    private Integer quantidade = 1;

    private List<@NotNull Integer> adicionais;
}
