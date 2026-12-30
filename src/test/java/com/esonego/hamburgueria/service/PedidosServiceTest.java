package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.PedidosRequestDto;
import com.esonego.hamburgueria.exception.InvalidRequestException;
import com.esonego.hamburgueria.exception.ResourceNotFoundException;
import com.esonego.hamburgueria.model.ClientesModel;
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
    void usaClienteExistenteNoCadastroEEdicao() {
        ClientesModel referencia = new ClientesModel();
        referencia.setId(1);
        ClientesModel existente = new ClientesModel();
        existente.setId(1);
        when(clientes.findById(1)).thenReturn(Optional.of(existente));
        when(pedidos.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        PedidosModel atual = new PedidosModel();
        atual.setId(2);
        when(pedidos.findById(2)).thenReturn(Optional.of(atual));
        PedidosRequestDto entrada = new PedidosRequestDto();
        entrada.setCliente(referencia);

        assertSame(existente, service.postPedidos(entrada).getCliente());
        assertNotNull(atual.getId());
        assertSame(existente, service.putPedidos(2, entrada).getCliente());
    }

    @Test
    void rejeitaClienteInexistenteOuSemId() {
        PedidosRequestDto entrada = new PedidosRequestDto();
        entrada.setCliente(new ClientesModel());
        assertThrows(InvalidRequestException.class, () -> service.postPedidos(entrada));
        entrada.getCliente().setId(99);
        assertThrows(ResourceNotFoundException.class, () -> service.postPedidos(entrada));
        verify(pedidos, never()).save(any());
    }
}
