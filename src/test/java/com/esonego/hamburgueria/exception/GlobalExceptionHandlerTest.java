package com.esonego.hamburgueria.exception;

import com.esonego.hamburgueria.controller.ClientesController;
import com.esonego.hamburgueria.service.ClientesService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.mock;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class GlobalExceptionHandlerTest {

    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.standaloneSetup(new ClientesController(mock(ClientesService.class)))
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void retornaBadRequestParaIdInvalido() throws Exception {
        mvc.perform(get("/clientes/abc")).andExpect(status().isBadRequest());
    }

    @Test
    void preservaStatusDeRoteamento() throws Exception {
        mvc.perform(patch("/clientes")).andExpect(status().isMethodNotAllowed());
        mvc.perform(get("/rota-inexistente")).andExpect(status().isNotFound());
    }
}
