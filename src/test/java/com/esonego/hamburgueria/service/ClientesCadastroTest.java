package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.ClientesRequestDto;
import com.esonego.hamburgueria.dto.ClientesResponseDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import jakarta.validation.Validator;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class ClientesCadastroTest {

    @Autowired
    private ClientesService service;

    @Autowired
    private Validator validator;

    @Test
    void aceitaComplementoAusenteEPadronizaEmail() {
        ClientesRequestDto entrada = new ClientesRequestDto();
        entrada.setNome("Ana");
        entrada.setSobrenome("Teste");
        entrada.setEmail("ANA@EXAMPLE.COM");
        entrada.setTelefone("11999999999");
        entrada.setCep("01001-000");
        entrada.setRua("Rua Teste");
        entrada.setNumero(10);
        assertTrue(validator.validate(entrada).isEmpty());
        ClientesResponseDto salvo = service.postClientes(entrada);
        assertEquals("ana@example.com", salvo.getEmail());
        assertNull(salvo.getComplemento());
        entrada.setCep("123");
        assertFalse(validator.validate(entrada).isEmpty());
    }
}
