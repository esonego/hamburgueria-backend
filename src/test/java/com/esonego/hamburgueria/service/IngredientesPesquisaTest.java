package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.IngredientesRequestDto;
import com.esonego.hamburgueria.dto.IngredientesResponseDto;
import com.esonego.hamburgueria.dto.LanchesRequestDto;
import com.esonego.hamburgueria.model.LanchesModel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class IngredientesPesquisaTest {

    @Autowired
    private LanchesService lanchesService;

    @Autowired
    private IngredientesService service;

    @Test
    void pesquisaPorLancheETexto() {
        LanchesRequestDto lanche = new LanchesRequestDto();
        lanche.setNome("Lanche Pesquisa Ingredientes");
        lanche.setPrecoVenda(BigDecimal.TEN);
        lanche.setPrecoCusto(BigDecimal.ONE);
        Integer lancheId = lanchesService.postLanches(lanche).getId();
        LanchesModel referencia = new LanchesModel();
        referencia.setId(lancheId);
        IngredientesRequestDto entrada = new IngredientesRequestDto();
        entrada.setLanche(referencia);
        entrada.setIngredientes("Queijo e tomate");
        IngredientesResponseDto salvo = service.postIngredientes(entrada);

        assertEquals(salvo.getId(), service.getIngredientes(lancheId, null).getFirst().getId());
        assertEquals(salvo.getId(), service.getIngredientes(null, "queijo e tomate").getFirst().getId());
        assertEquals(salvo.getId(), service.getIngredientes(lancheId, "QUEIJO").getFirst().getId());
        assertTrue(service.getIngredientes(lancheId, "inexistente").isEmpty());
    }
}
