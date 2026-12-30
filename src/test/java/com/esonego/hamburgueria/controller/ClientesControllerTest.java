package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.dto.ClientesResponseDto;
import com.esonego.hamburgueria.exception.GlobalExceptionHandler;
import com.esonego.hamburgueria.service.ClientesService;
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

class ClientesControllerTest {

    private ClientesService service;
    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        service = mock(ClientesService.class);
        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();
        mvc = MockMvcBuilders.standaloneSetup(new ClientesController(service))
                .setControllerAdvice(new GlobalExceptionHandler())
                .setValidator(validator)
                .build();
    }

    @Test
    void consultaECadastraEEdita() throws Exception {
        ClientesResponseDto resposta = new ClientesResponseDto();
        resposta.setId(1);
        when(service.getClientes()).thenReturn(List.of(resposta));
        when(service.getClientes(1)).thenReturn(resposta);
        when(service.postClientes(any())).thenReturn(resposta);
        when(service.putClientes(eq(1), any())).thenReturn(resposta);

        mvc.perform(get("/clientes")).andExpect(status().isOk());
        mvc.perform(get("/clientes/1")).andExpect(status().isOk());
        String corpo = "{\"nome\":\"Teste\",\"sobrenome\":\"Teste\",\"email\":\"teste@example.com\",\"telefone\":\"11999999999\",\"cep\":\"01001000\",\"rua\":\"Rua Teste\",\"numero\":10,\"complemento\":\"A\"}";
        mvc.perform(post("/clientes").contentType(MediaType.APPLICATION_JSON).content(corpo))
                .andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));
        mvc.perform(put("/clientes/1").contentType(MediaType.APPLICATION_JSON).content(corpo))
                .andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));
        mvc.perform(delete("/clientes/1")).andExpect(status().isOk());
        verify(service).deleteClientes(1);
    }

    @Test
    void pesquisaPorNomeEEmail() throws Exception {
        when(service.getClientes("Ana", "example.com")).thenReturn(List.of());
        mvc.perform(get("/clientes").param("nome", " Ana ").param("email", " example.com "))
                .andExpect(status().isOk());
        verify(service).getClientes(" Ana ", " example.com ");
    }

    @Test
    void rejeitaCamposObrigatoriosAusentes() throws Exception {
        mvc.perform(post("/clientes").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest());
        mvc.perform(put("/clientes/1").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest());
        mvc.perform(post("/clientes").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"Teste\",\"sobrenome\":\"Teste\",\"email\":\"invalido\",\"telefone\":\"11999999999\",\"cep\":\"01001000\",\"rua\":\"Rua Teste\",\"numero\":10,\"complemento\":\"A\"}"))
                .andExpect(status().isBadRequest());
        verifyNoInteractions(service);
    }
}
