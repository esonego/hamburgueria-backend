package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.dto.IngredientesResponseDto;
import com.esonego.hamburgueria.exception.GlobalExceptionHandler;
import com.esonego.hamburgueria.service.IngredientesService;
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

class IngredientesControllerTest {

    private IngredientesService service;
    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        service = mock(IngredientesService.class);
        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();
        mvc = MockMvcBuilders.standaloneSetup(new IngredientesController(service))
                .setControllerAdvice(new GlobalExceptionHandler())
                .setValidator(validator)
                .build();
    }

    @Test
    void consultaECadastraEEdita() throws Exception {
        IngredientesResponseDto resposta = new IngredientesResponseDto();
        resposta.setId(1);
        when(service.getIngredientes()).thenReturn(List.of(resposta));
        when(service.getIngredientesId(1)).thenReturn(resposta);
        when(service.postIngredientes(any())).thenReturn(resposta);
        when(service.putIngredientes(eq(1), any())).thenReturn(resposta);

        mvc.perform(get("/ingredientes")).andExpect(status().isOk());
        mvc.perform(get("/ingredientes/1")).andExpect(status().isOk());
        String corpo = "{\"lanche\":{\"id\":1},\"ingredientes\":\"Queijo\"}";
        mvc.perform(post("/ingredientes").contentType(MediaType.APPLICATION_JSON).content(corpo))
                .andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));
        mvc.perform(put("/ingredientes/1").contentType(MediaType.APPLICATION_JSON).content(corpo))
                .andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));
        mvc.perform(delete("/ingredientes/1")).andExpect(status().isOk());
        verify(service).deleteIngredientes(1);
    }

    @Test
    void pesquisaPorLancheEIngredientes() throws Exception {
        when(service.getIngredientes(1, "queijo")).thenReturn(List.of());
        mvc.perform(get("/ingredientes").param("lancheId", "1").param("ingredientes", "queijo"))
                .andExpect(status().isOk());
        verify(service).getIngredientes(1, "queijo");
    }

    @Test
    void rejeitaCamposObrigatoriosAusentes() throws Exception {
        mvc.perform(post("/ingredientes").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest());
        mvc.perform(put("/ingredientes/1").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest());
        verifyNoInteractions(service);
    }
}
