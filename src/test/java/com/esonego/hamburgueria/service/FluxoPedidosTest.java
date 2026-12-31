package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.*;
import com.esonego.hamburgueria.exception.InvalidRequestException;
import com.esonego.hamburgueria.exception.PedidoFinalizadoException;
import com.esonego.hamburgueria.model.*;
import com.esonego.hamburgueria.repository.PedidosRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Propagation;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class FluxoPedidosTest {

    @Autowired private LanchesService lanches;
    @Autowired private BebidasService bebidas;
    @Autowired private AdicionaisService adicionais;
    @Autowired private ItemPedidosService itens;
    @Autowired private PedidosService pedidos;
    @Autowired private PedidosRepository pedidosRepository;

    private LanchesModel lanche() {
        LanchesRequestDto entrada = new LanchesRequestDto();
        entrada.setNome("Lanche fluxo");
        entrada.setPrecoVenda(new BigDecimal("20.00"));
        entrada.setPrecoCusto(new BigDecimal("10.00"));
        LanchesModel ref = new LanchesModel();
        ref.setId(lanches.postLanches(entrada).getId());
        return ref;
    }

    @Test
    void registraPrecosFinalizaEImpedemAlteracoes() {
        LanchesModel lanche = lanche();
        BebidasRequestDto bebida = new BebidasRequestDto();
        bebida.setNome("Suco fluxo");
        bebida.setPrecoVenda(new BigDecimal("5.00"));
        bebida.setPrecoCusto(new BigDecimal("2.00"));
        BebidasModel bebidaRef = new BebidasModel();
        bebidaRef.setId(bebidas.postBebidas(bebida).getId());

        AdicionaisRequestDto extra = new AdicionaisRequestDto();
        extra.setNome("Queijo fluxo");
        extra.setPreco(new BigDecimal("2.50"));
        Integer adicionalId = adicionais.postAdicionais(extra).getId();

        PedidosModel pedido = new PedidosModel();
        pedido.setId(pedidos.postPedidos(new PedidosRequestDto()).getId());
        ItemPedidosRequestDto sanduiche = new ItemPedidosRequestDto();
        sanduiche.setPedido(pedido);
        sanduiche.setLanche(lanche);
        sanduiche.setQuantidade(3);
        sanduiche.setAdicionais(List.of(adicionalId));
        Integer itemId = itens.postItemPedidos(sanduiche).getId();

        ItemPedidosRequestDto suco = new ItemPedidosRequestDto();
        suco.setPedido(pedido);
        suco.setBebida(bebidaRef);
        itens.postItemPedidos(suco);

        extra.setPreco(new BigDecimal("9.00"));
        adicionais.putAdicionais(adicionalId, extra);
        LanchesRequestDto novoPreco = new LanchesRequestDto();
        novoPreco.setNome("Lanche fluxo");
        novoPreco.setPrecoVenda(new BigDecimal("30.00"));
        novoPreco.setPrecoCusto(new BigDecimal("10.00"));
        lanches.putLanches(lanche.getId(), novoPreco);
        assertEquals(0, new BigDecimal("72.50").compareTo(pedidos.getPedidosResumo(pedido.getId()).getTotalPedido()));
        assertTrue(pedidos.finalizarPedidos(pedido.getId()).isFinalizado());
        assertTrue(pedidos.finalizarPedidos(pedido.getId()).isFinalizado());
        assertThrows(PedidoFinalizadoException.class, () -> itens.putItemPedidos(itemId, sanduiche));
        assertThrows(PedidoFinalizadoException.class, () -> itens.deleteItemPedidos(itemId));
        assertThrows(PedidoFinalizadoException.class, () -> pedidos.deletePedidos(pedido.getId()));
        assertThrows(PedidoFinalizadoException.class, () -> pedidos.putPedidos(pedido.getId(), new PedidosRequestDto()));
    }

    @Test
    void rejeitaAdicionalEspecificoDeOutroLancheEQuantidadeInvalida() {
        LanchesModel primeiro = lanche();
        LanchesModel segundo = lanche();
        AdicionaisRequestDto extra = new AdicionaisRequestDto();
        extra.setNome("Especial");
        extra.setPreco(BigDecimal.ONE);
        extra.setLanche(segundo);
        Integer id = adicionais.postAdicionais(extra).getId();
        PedidosModel pedido = new PedidosModel();
        pedido.setId(pedidos.postPedidos(new PedidosRequestDto()).getId());
        ItemPedidosRequestDto entrada = new ItemPedidosRequestDto();
        entrada.setPedido(pedido);
        entrada.setLanche(primeiro);
        entrada.setQuantidade(0);
        assertThrows(InvalidRequestException.class, () -> itens.postItemPedidos(entrada));
        entrada.setQuantidade(1);
        entrada.setAdicionais(List.of(id));
        assertThrows(InvalidRequestException.class, () -> itens.postItemPedidos(entrada));
    }

    @Test
    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    void cadastroCompletoFazRollbackEmFalha() {
        long antes = pedidosRepository.count();
        PedidosRequestDto entrada = new PedidosRequestDto();
        entrada.setItens(List.of(new ItemPedidosRequestDto()));
        assertThrows(InvalidRequestException.class, () -> pedidos.postPedidos(entrada));
        assertEquals(antes, pedidosRepository.count());
    }
}
