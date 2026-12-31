package com.esonego.hamburgueria.dto;

import com.esonego.hamburgueria.model.ClientesModel;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PedidosRequestDto {

    private ClientesModel cliente;

    @Valid
    private List<ItemPedidosRequestDto> itens;
}
