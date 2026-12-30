package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.LanchesRequestDto;
import com.esonego.hamburgueria.dto.LanchesResponseDto;
import com.esonego.hamburgueria.exception.InvalidRequestException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class LanchesOrdemPrecoTest {

    @Autowired
    private LanchesService service;

    @Test
    void ordenaPorPrecoECalculaMargem() {
        LanchesRequestDto entrada = new LanchesRequestDto();
        entrada.setNome("lanche ordem teste");
        entrada.setPrecoVenda(new BigDecimal("20"));
        entrada.setPrecoCusto(new BigDecimal("8"));
        service.postLanches(entrada);
        entrada.setPrecoVenda(new BigDecimal("10"));
        service.postLanches(entrada);

        List<LanchesResponseDto> crescente = service.getLanches("lanche ordem teste", "asc");
        List<LanchesResponseDto> decrescente = service.getLanches("lanche ordem teste", "desc");
        assertEquals(0, new BigDecimal("10").compareTo(crescente.getFirst().getPrecoVenda()));
        assertEquals(0, new BigDecimal("20").compareTo(decrescente.getFirst().getPrecoVenda()));
        assertEquals(0, new BigDecimal("60.00").compareTo(decrescente.getFirst().getMargemPercentual()));
        assertThrows(InvalidRequestException.class, () -> service.getLanches(null, "invalida"));
    }
}
