package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.ClientesRequestDto;
import com.esonego.hamburgueria.dto.PedidosRequestDto;
import com.esonego.hamburgueria.dto.PedidosResponseDto;
import com.esonego.hamburgueria.model.ClientesModel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class PedidosPesquisaTest {

    @Autowired
    private ClientesService clientesService;

    @Autowired
    private PedidosService service;

    @Test
    void pesquisaPorClienteEData() {
        ClientesRequestDto cliente = new ClientesRequestDto();
        cliente.setNome("Cliente Pesquisa Pedidos");
        cliente.setSobrenome("Teste");
        cliente.setEmail("pedidos.pesquisa@example.com");
        cliente.setTelefone("11999999999");
        cliente.setCep("01001000");
        cliente.setRua("Rua Teste");
        cliente.setNumero(10);
        Integer clienteId = clientesService.postClientes(cliente).getId();
        ClientesModel referencia = new ClientesModel();
        referencia.setId(clienteId);
        PedidosRequestDto entrada = new PedidosRequestDto();
        entrada.setCliente(referencia);
        PedidosResponseDto salvo = service.postPedidos(entrada);
        LocalDate hoje = LocalDate.now();

        assertEquals(salvo.getId(), service.getPedidos(clienteId, null).getFirst().getId());
        assertTrue(service.getPedidos(null, hoje).stream().anyMatch(p -> p.getId().equals(salvo.getId())));
        assertEquals(salvo.getId(), service.getPedidos(clienteId, hoje).getFirst().getId());
        assertTrue(service.getPedidos(clienteId, hoje.minusDays(1)).isEmpty());
        assertTrue(service.getPedidos(clienteId, hoje.plusDays(1)).isEmpty());
    }
}
