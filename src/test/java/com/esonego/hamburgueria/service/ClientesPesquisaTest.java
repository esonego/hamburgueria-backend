package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.ClientesRequestDto;
import com.esonego.hamburgueria.dto.ClientesResponseDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class ClientesPesquisaTest {

    @Autowired
    private ClientesService service;

    @Test
    void pesquisaPorNomeEEmailSeparadosOuCombinados() {
        ClientesRequestDto entrada = new ClientesRequestDto();
        entrada.setNome("Ana Pesquisa");
        entrada.setSobrenome("Teste");
        entrada.setEmail("ana.pesquisa@example.com");
        entrada.setTelefone("11999999999");
        entrada.setCep("01001000");
        entrada.setRua("Rua Teste");
        entrada.setNumero(10);
        entrada.setComplemento("A");
        ClientesResponseDto salvo = service.postClientes(entrada);

        List<ClientesResponseDto> porNome = service.getClientes("ana pesquisa", null);
        List<ClientesResponseDto> porEmail = service.getClientes(null, "ana.pesquisa");
        List<ClientesResponseDto> combinado = service.getClientes("ANA PESQUISA", "example.com");
        assertEquals(salvo.getId(), porNome.getFirst().getId());
        assertEquals(salvo.getId(), porEmail.getFirst().getId());
        assertEquals(salvo.getId(), combinado.getFirst().getId());
        assertTrue(service.getClientes("ana pesquisa", "outro@email.com").isEmpty());
    }
}
