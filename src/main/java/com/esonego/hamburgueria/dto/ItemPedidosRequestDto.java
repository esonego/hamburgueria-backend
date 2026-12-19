package com.esonego.hamburgueria.dto;

import com.esonego.hamburgueria.model.BebidasModel;
import com.esonego.hamburgueria.model.LanchesModel;
import com.esonego.hamburgueria.model.PedidosModel;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ItemPedidosRequestDto {

    @NotNull(message = "Campo pedido precisa estar preenchido")
    private PedidosModel pedido;

    @NotNull(message = "Campo lanche precisa estar preenchido")
    private LanchesModel lanche;

    @NotNull(message = "Campo bebida precisa estar preenchido")
    private BebidasModel bebida;
}