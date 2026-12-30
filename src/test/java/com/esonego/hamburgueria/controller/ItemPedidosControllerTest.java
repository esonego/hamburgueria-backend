package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.exception.GlobalExceptionHandler;
import com.esonego.hamburgueria.model.BebidasModel;
import com.esonego.hamburgueria.model.ItemPedidosModel;
import com.esonego.hamburgueria.model.LanchesModel;
import com.esonego.hamburgueria.model.PedidosModel;
import com.esonego.hamburgueria.repository.BebidasRepository;
import com.esonego.hamburgueria.repository.ItemPedidosRepository;
import com.esonego.hamburgueria.repository.LanchesRepository;
import com.esonego.hamburgueria.repository.PedidosRepository;
import com.esonego.hamburgueria.service.ItemPedidosService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class ItemPedidosControllerTest {

    private final ItemPedidosRepository itens = mock(ItemPedidosRepository.class);
    private final PedidosRepository pedidos = mock(PedidosRepository.class);
    private final LanchesRepository lanches = mock(LanchesRepository.class);
    private final BebidasRepository bebidas = mock(BebidasRepository.class);
    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        ItemPedidosService service = new ItemPedidosService(itens, pedidos, lanches, bebidas);
        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();
        mvc = MockMvcBuilders.standaloneSetup(new ItemPedidosController(service))
                .setControllerAdvice(new GlobalExceptionHandler())
                .setValidator(validator)
                .build();
    }

    @Test
    void pesquisaPorPedidoELanche() throws Exception {
        mvc.perform(get("/itemPedidos").param("pedidoId", "1").param("lancheId", "2"))
                .andExpect(status().isOk());
        verify(itens).findByPedidoIdAndLancheId(1, 2);
    }

    @Test
    void cadastraComReferenciasExistentes() throws Exception {
        PedidosModel pedido = new PedidosModel();
        pedido.setId(1);
        LanchesModel lanche = new LanchesModel();
        lanche.setId(2);
        BebidasModel bebida = new BebidasModel();
        bebida.setId(3);
        when(pedidos.findById(1)).thenReturn(Optional.of(pedido));
        when(lanches.findById(2)).thenReturn(Optional.of(lanche));
        when(bebidas.findById(3)).thenReturn(Optional.of(bebida));
        when(itens.save(any())).thenAnswer(invocation -> {
            ItemPedidosModel item = invocation.getArgument(0);
            item.setId(4);
            return item;
        });

        mvc.perform(post("/itemPedidos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"pedido\":{\"id\":1},\"lanche\":{\"id\":2},\"bebida\":{\"id\":3}}"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.id").value(4));
    }

    @Test
    void rejeitaReferenciaSemId() throws Exception {
        mvc.perform(post("/itemPedidos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"pedido\":{},\"lanche\":{\"id\":2},\"bebida\":{\"id\":3}}"))
                .andExpect(status().isBadRequest());
        verify(itens, never()).save(any());
    }

    @Test
    void rejeitaReferenciaInexistente() throws Exception {
        mvc.perform(post("/itemPedidos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"pedido\":{\"id\":99},\"lanche\":{\"id\":2},\"bebida\":{\"id\":3}}"))
                .andExpect(status().isNotFound());
        verify(itens, never()).save(any());
    }

    @Test
    void consultaEditaEDeletaPorId() throws Exception {
        ItemPedidosModel item = new ItemPedidosModel();
        item.setId(4);
        when(itens.findById(4)).thenReturn(Optional.of(item));
        when(itens.existsById(4)).thenReturn(true);
        mvc.perform(get("/itemPedidos/4")).andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(4));
        mvc.perform(delete("/itemPedidos/4")).andExpect(status().isOk());
        verify(itens).deleteById(4);
        mvc.perform(put("/itemPedidos/4").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest());
    }
}
