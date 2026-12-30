package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.LanchesRequestDto;
import com.esonego.hamburgueria.dto.LanchesResponseDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class LanchesPesquisaTest {

    @Autowired
    private LanchesService service;

    @Test
    void pesquisaPorNomeECalculaLucroUnitario() {
        LanchesRequestDto entrada = new LanchesRequestDto();
        entrada.setNome("X Salada Pesquisa");
        entrada.setPrecoVenda(new BigDecimal("25.00"));
        entrada.setPrecoCusto(new BigDecimal("10.00"));
        LanchesResponseDto salvo = service.postLanches(entrada);

        List<LanchesResponseDto> resultado = service.getLanches("salada pesquisa");
        assertEquals(1, resultado.size());
        assertEquals(salvo.getId(), resultado.getFirst().getId());
        assertEquals(0, new BigDecimal("15.00").compareTo(resultado.getFirst().getLucroUnitario()));
        assertEquals(0, new BigDecimal("15.00").compareTo(service.getLanchesId(salvo.getId()).getLucroUnitario()));
        assertTrue(service.getLanches("inexistente pesquisa").isEmpty());
    }
}
