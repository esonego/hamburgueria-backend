package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.BebidasRequestDto;
import com.esonego.hamburgueria.dto.BebidasResponseDto;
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
class BebidasOrdemPrecoTest {

    @Autowired
    private BebidasService service;

    @Test
    void ordenaPorPrecoECalculaMargem() {
        BebidasRequestDto entrada = new BebidasRequestDto();
        entrada.setNome("bebida ordem teste");
        entrada.setPrecoVenda(new BigDecimal("20"));
        entrada.setPrecoCusto(new BigDecimal("8"));
        service.postBebidas(entrada);
        entrada.setPrecoVenda(new BigDecimal("10"));
        service.postBebidas(entrada);

        List<BebidasResponseDto> crescente = service.getBebidas("bebida ordem teste", "asc");
        List<BebidasResponseDto> decrescente = service.getBebidas("bebida ordem teste", "desc");
        assertEquals(0, new BigDecimal("10").compareTo(crescente.getFirst().getPrecoVenda()));
        assertEquals(0, new BigDecimal("20").compareTo(decrescente.getFirst().getPrecoVenda()));
        assertEquals(0, new BigDecimal("60.00").compareTo(decrescente.getFirst().getMargemPercentual()));
        assertThrows(InvalidRequestException.class, () -> service.getBebidas(null, "invalida"));
    }
}
