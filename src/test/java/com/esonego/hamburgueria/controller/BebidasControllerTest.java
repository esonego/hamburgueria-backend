package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.dto.BebidasResponseDto;
import com.esonego.hamburgueria.exception.GlobalExceptionHandler;
import com.esonego.hamburgueria.service.BebidasService;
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

class BebidasControllerTest {

    private BebidasService service;
    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        service = mock(BebidasService.class);
        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();
        mvc = MockMvcBuilders.standaloneSetup(new BebidasController(service))
                .setControllerAdvice(new GlobalExceptionHandler())
                .setValidator(validator)
                .build();
    }

    @Test
    void consultaECadastraEEdita() throws Exception {
        BebidasResponseDto resposta = new BebidasResponseDto();
        resposta.setId(1);
        when(service.getBebidas()).thenReturn(List.of(resposta));
        when(service.getBebidasId(1)).thenReturn(resposta);
        when(service.postBebidas(any())).thenReturn(resposta);
        when(service.putBebibdas(eq(1), any())).thenReturn(resposta);

        mvc.perform(get("/bebidas")).andExpect(status().isOk());
        mvc.perform(get("/bebidas/1")).andExpect(status().isOk());
        String corpo = "{\"nome\":\"Teste\",\"precoVenda\":20,\"precoCusto\":10}";
        mvc.perform(post("/bebidas").contentType(MediaType.APPLICATION_JSON).content(corpo))
                .andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));
        mvc.perform(put("/bebidas/1").contentType(MediaType.APPLICATION_JSON).content(corpo))
                .andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));
        mvc.perform(delete("/bebidas/1")).andExpect(status().isOk());
        verify(service).deleteBebidas(1);
    }

    @Test
    void pesquisaPorNome() throws Exception {
        when(service.getBebidas("Suco")).thenReturn(List.of());
        mvc.perform(get("/bebidas").param("nome", " Suco ")).andExpect(status().isOk());
        verify(service).getBebidas("Suco");
    }

    @Test
    void rejeitaCamposObrigatoriosAusentes() throws Exception {
        mvc.perform(post("/bebidas").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest());
        mvc.perform(put("/bebidas/1").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest());
        verifyNoInteractions(service);
    }
}
