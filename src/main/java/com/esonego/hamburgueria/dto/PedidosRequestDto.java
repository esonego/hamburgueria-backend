package com.esonego.hamburgueria.dto;

import com.esonego.hamburgueria.model.ClientesModel;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PedidosRequestDto {

    @NotNull(message = "Campo cliente precisa estar preenchido")
    private ClientesModel cliente;
}
