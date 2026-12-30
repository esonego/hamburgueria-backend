package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.dto.PedidosResponseDto;
import com.esonego.hamburgueria.exception.GlobalExceptionHandler;
import com.esonego.hamburgueria.service.PedidosService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class PedidosControllerTest {

    private PedidosService service;
    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        service = mock(PedidosService.class);
        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();
        mvc = MockMvcBuilders.standaloneSetup(new PedidosController(service))
                .setControllerAdvice(new GlobalExceptionHandler())
                .setValidator(validator)
                .build();
    }

    @Test
    void consultaECadastraEEdita() throws Exception {
        PedidosResponseDto resposta = new PedidosResponseDto();
        resposta.setId(1);
        when(service.getPedidos()).thenReturn(List.of(resposta));
        when(service.getPedidosId(1)).thenReturn(resposta);
        when(service.postPedidos(any())).thenReturn(resposta);
        when(service.putPedidos(eq(1), any())).thenReturn(resposta);

        mvc.perform(get("/pedidos")).andExpect(status().isOk());
        mvc.perform(get("/pedidos/1")).andExpect(status().isOk());
        String corpo = "{\"cliente\":{\"id\":1}}";
        mvc.perform(post("/pedidos").contentType(MediaType.APPLICATION_JSON).content(corpo))
                .andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));
        mvc.perform(put("/pedidos/1").contentType(MediaType.APPLICATION_JSON).content(corpo))
                .andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));
        mvc.perform(delete("/pedidos/1")).andExpect(status().isOk());
        verify(service).deletePedidos(1);
    }

    @Test
    void pesquisaPorClienteEData() throws Exception {
        java.time.LocalDate data = java.time.LocalDate.of(2026, 1, 10);
        when(service.getPedidos(1, data)).thenReturn(List.of());
        mvc.perform(get("/pedidos").param("clienteId", "1").param("data", "2026-01-10"))
                .andExpect(status().isOk());
        verify(service).getPedidos(1, data);
        mvc.perform(get("/pedidos").param("data", "data-invalida")).andExpect(status().isBadRequest());
    }

    @Test
    void rejeitaCamposObrigatoriosAusentes() throws Exception {
        mvc.perform(post("/pedidos").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest());
        mvc.perform(put("/pedidos/1").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest());
        verifyNoInteractions(service);
    }
}
