package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.BebidasRequestDto;
import com.esonego.hamburgueria.dto.BebidasResponseDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class BebidasPesquisaTest {

    @Autowired
    private BebidasService service;

    @Test
    void pesquisaPorNomeECalculaLucroUnitario() {
        BebidasRequestDto entrada = new BebidasRequestDto();
        entrada.setNome("Suco de Uva Pesquisa");
        entrada.setPrecoVenda(new BigDecimal("8.00"));
        entrada.setPrecoCusto(new BigDecimal("3.00"));
        BebidasResponseDto salvo = service.postBebidas(entrada);

        List<BebidasResponseDto> resultado = service.getBebidas("uva pesquisa");
        assertEquals(1, resultado.size());
        assertEquals(salvo.getId(), resultado.getFirst().getId());
        assertEquals(0, new BigDecimal("5.00").compareTo(resultado.getFirst().getLucroUnitario()));
        assertEquals(0, new BigDecimal("5.00").compareTo(service.getBebidasId(salvo.getId()).getLucroUnitario()));
        assertTrue(service.getBebidas("inexistente pesquisa").isEmpty());
    }
}
