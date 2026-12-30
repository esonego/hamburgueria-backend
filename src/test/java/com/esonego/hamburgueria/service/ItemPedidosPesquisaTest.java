package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.BebidasRequestDto;
import com.esonego.hamburgueria.dto.ClientesRequestDto;
import com.esonego.hamburgueria.dto.ItemPedidosRequestDto;
import com.esonego.hamburgueria.dto.LanchesRequestDto;
import com.esonego.hamburgueria.dto.PedidosRequestDto;
import com.esonego.hamburgueria.model.BebidasModel;
import com.esonego.hamburgueria.model.ClientesModel;
import com.esonego.hamburgueria.model.LanchesModel;
import com.esonego.hamburgueria.model.PedidosModel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class ItemPedidosPesquisaTest {

    @Autowired
    private ClientesService clientesService;

    @Autowired
    private LanchesService lanchesService;

    @Autowired
    private BebidasService bebidasService;

    @Autowired
    private PedidosService pedidosService;

    @Autowired
    private ItemPedidosService service;

    @Test
    void pesquisaPorPedidoELanche() {
        ClientesRequestDto cliente = new ClientesRequestDto();
        cliente.setNome("Cliente Pesquisa Itens");
        cliente.setSobrenome("Teste");
        cliente.setEmail("itens.pesquisa@example.com");
        cliente.setTelefone("11999999999");
        cliente.setCep("01001000");
        cliente.setRua("Rua Teste");
        cliente.setNumero(10);
        ClientesModel clienteRef = new ClientesModel();
        clienteRef.setId(clientesService.postClientes(cliente).getId());

        LanchesRequestDto lanche = new LanchesRequestDto();
        lanche.setNome("Lanche Pesquisa Itens");
        lanche.setPrecoVenda(BigDecimal.TEN);
        lanche.setPrecoCusto(BigDecimal.ONE);
        LanchesModel lancheRef = new LanchesModel();
        lancheRef.setId(lanchesService.postLanches(lanche).getId());

        BebidasRequestDto bebida = new BebidasRequestDto();
        bebida.setNome("Bebida Pesquisa Itens");
        bebida.setPrecoVenda(BigDecimal.TEN);
        bebida.setPrecoCusto(BigDecimal.ONE);
        BebidasModel bebidaRef = new BebidasModel();
        bebidaRef.setId(bebidasService.postBebidas(bebida).getId());

        PedidosRequestDto pedido = new PedidosRequestDto();
        pedido.setCliente(clienteRef);
        PedidosModel pedidoRef = new PedidosModel();
        pedidoRef.setId(pedidosService.postPedidos(pedido).getId());

        ItemPedidosRequestDto entrada = new ItemPedidosRequestDto();
        entrada.setPedido(pedidoRef);
        entrada.setLanche(lancheRef);
        entrada.setBebida(bebidaRef);
        Integer id = service.postItemPedidos(entrada).getId();

        assertEquals(id, service.getItemPedidos(pedidoRef.getId(), null).getFirst().getId());
        assertEquals(id, service.getItemPedidos(null, lancheRef.getId()).getFirst().getId());
        assertEquals(id, service.getItemPedidos(pedidoRef.getId(), lancheRef.getId()).getFirst().getId());
        assertTrue(service.getItemPedidos(pedidoRef.getId(), Integer.MAX_VALUE).isEmpty());
        var resumo = pedidosService.getPedidosResumo(pedidoRef.getId());
        assertEquals(id, resumo.getItens().getFirst().getId());
        assertEquals(0, new BigDecimal("20").compareTo(resumo.getTotalAtual()));
    }
}
