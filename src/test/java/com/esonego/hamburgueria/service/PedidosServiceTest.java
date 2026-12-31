package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.PedidosRequestDto;
import com.esonego.hamburgueria.exception.PedidoFinalizadoException;
import com.esonego.hamburgueria.exception.ResourceNotFoundException;
import com.esonego.hamburgueria.model.PedidosModel;
import com.esonego.hamburgueria.repository.ClientesRepository;
import com.esonego.hamburgueria.repository.PedidosRepository;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PedidosServiceTest {

    private final PedidosRepository pedidos = mock(PedidosRepository.class);
    private final ClientesRepository clientes = mock(ClientesRepository.class);
    private final PedidosService service = new PedidosService(pedidos, clientes, mock(ItemPedidosService.class));

    @Test
    void permitePedidoSemCliente() {
        when(pedidos.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        assertNull(service.postPedidos(new PedidosRequestDto()).getCliente());
    }

    @Test
    void rejeitaClienteInexistente() {
        var entrada = new PedidosRequestDto();
        var cliente = new com.esonego.hamburgueria.model.ClientesModel();
        cliente.setId(99);
        entrada.setCliente(cliente);
        assertThrows(ResourceNotFoundException.class, () -> service.postPedidos(entrada));
    }

    @Test
    void pedidoFinalizadoNaoPodeSerEditadoOuExcluido() {
        PedidosModel pedido = new PedidosModel();
        pedido.setFinalizado(true);
        when(pedidos.buscarParaAlterar(1)).thenReturn(Optional.of(pedido));
        assertThrows(PedidoFinalizadoException.class, () -> service.putPedidos(1, new PedidosRequestDto()));
        assertThrows(PedidoFinalizadoException.class, () -> service.deletePedidos(1));
        assertTrue(service.finalizarPedidos(1).isFinalizado());
    }
}
