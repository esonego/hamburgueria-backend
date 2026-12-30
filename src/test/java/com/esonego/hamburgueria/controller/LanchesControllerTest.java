package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.dto.LanchesResponseDto;
import com.esonego.hamburgueria.exception.GlobalExceptionHandler;
import com.esonego.hamburgueria.service.LanchesService;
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

class LanchesControllerTest {

    private LanchesService service;
    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        service = mock(LanchesService.class);
        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();
        mvc = MockMvcBuilders.standaloneSetup(new LanchesController(service))
                .setControllerAdvice(new GlobalExceptionHandler())
                .setValidator(validator)
                .build();
    }

    @Test
    void consultaECadastraEEdita() throws Exception {
        LanchesResponseDto resposta = new LanchesResponseDto();
        resposta.setId(1);
        when(service.getLanches()).thenReturn(List.of(resposta));
        when(service.getLanchesId(1)).thenReturn(resposta);
        when(service.postLanches(any())).thenReturn(resposta);
        when(service.putLanches(eq(1), any())).thenReturn(resposta);

        mvc.perform(get("/lanches")).andExpect(status().isOk());
        mvc.perform(get("/lanches/1")).andExpect(status().isOk());
        String corpo = "{\"nome\":\"Teste\",\"precoVenda\":20,\"precoCusto\":10}";
        mvc.perform(post("/lanches").contentType(MediaType.APPLICATION_JSON).content(corpo))
                .andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));
        mvc.perform(put("/lanches/1").contentType(MediaType.APPLICATION_JSON).content(corpo))
                .andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));
        mvc.perform(delete("/lanches/1")).andExpect(status().isOk());
        verify(service).deleteLanches(1);
    }

    @Test
    void pesquisaPorNome() throws Exception {
        when(service.getLanches("Salada")).thenReturn(List.of());
        mvc.perform(get("/lanches").param("nome", " Salada ")).andExpect(status().isOk());
        verify(service).getLanches("Salada");
    }

    @Test
    void rejeitaCamposObrigatoriosAusentes() throws Exception {
        mvc.perform(post("/lanches").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest());
        mvc.perform(put("/lanches/1").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest());
        verifyNoInteractions(service);
    }
}
