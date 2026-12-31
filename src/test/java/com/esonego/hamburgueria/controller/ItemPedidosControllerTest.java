package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.exception.GlobalExceptionHandler;
import com.esonego.hamburgueria.model.LanchesModel;
import com.esonego.hamburgueria.model.PedidosModel;
import com.esonego.hamburgueria.repository.*;
import com.esonego.hamburgueria.service.ItemPedidosService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import java.math.BigDecimal;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class ItemPedidosControllerTest {

    private final ItemPedidosRepository itens = mock(ItemPedidosRepository.class);
    private final PedidosRepository pedidos = mock(PedidosRepository.class);
    private final LanchesRepository lanches = mock(LanchesRepository.class);
    private final BebidasRepository bebidas = mock(BebidasRepository.class);
    private final AdicionaisRepository adicionais = mock(AdicionaisRepository.class);
    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        ItemPedidosService service = new ItemPedidosService(itens, pedidos, lanches, bebidas, adicionais);
        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();
        mvc = MockMvcBuilders.standaloneSetup(new ItemPedidosController(service))
                .setControllerAdvice(new GlobalExceptionHandler())
                .setValidator(validator).build();
    }

    @Test
    void pesquisaPorPedidoELanche() throws Exception {
        mvc.perform(get("/itemPedidos").param("pedidoId", "1").param("lancheId", "2"))
                .andExpect(status().isOk());
        verify(itens).findByPedidoIdAndLancheId(1, 2);
    }

    @Test
    void cadastraProdutoIndependente() throws Exception {
        PedidosModel pedido = new PedidosModel();
        pedido.setId(1);
        LanchesModel lanche = new LanchesModel();
        lanche.setId(2);
        lanche.setPrecoVenda(BigDecimal.TEN);
        when(pedidos.buscarParaAlterar(1)).thenReturn(Optional.of(pedido));
        when(lanches.findById(2)).thenReturn(Optional.of(lanche));
        when(itens.save(any())).thenAnswer(invocation -> {
            var item = invocation.<com.esonego.hamburgueria.model.ItemPedidosModel>getArgument(0);
            item.setId(4);
            return item;
        });
        mvc.perform(post("/itemPedidos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"pedido\":{\"id\":1},\"lanche\":{\"id\":2},\"quantidade\":2}"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.id").value(4))
                .andExpect(jsonPath("$.valorTotal").value(20));
    }

    @Test
    void rejeitaProdutosInvalidosEQuantidade() throws Exception {
        when(pedidos.buscarParaAlterar(1)).thenReturn(Optional.of(new PedidosModel()));
        for (String corpo : new String[]{
                "{\"pedido\":{\"id\":1}}",
                "{\"pedido\":{\"id\":1},\"lanche\":{\"id\":2},\"bebida\":{\"id\":3}}",
                "{\"pedido\":{\"id\":1},\"lanche\":{\"id\":2},\"quantidade\":0}"}) {
            mvc.perform(post("/itemPedidos").contentType(MediaType.APPLICATION_JSON).content(corpo))
                    .andExpect(status().isBadRequest());
        }
        verify(itens, never()).save(any());
    }
}
