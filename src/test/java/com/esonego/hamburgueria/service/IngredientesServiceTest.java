package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.IngredientesRequestDto;
import com.esonego.hamburgueria.exception.InvalidRequestException;
import com.esonego.hamburgueria.exception.ResourceNotFoundException;
import com.esonego.hamburgueria.model.IngredientesModel;
import com.esonego.hamburgueria.model.LanchesModel;
import com.esonego.hamburgueria.repository.IngredientesRepository;
import com.esonego.hamburgueria.repository.LanchesRepository;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class IngredientesServiceTest {

    private final IngredientesRepository ingredientes = mock(IngredientesRepository.class);
    private final LanchesRepository lanches = mock(LanchesRepository.class);
    private final IngredientesService service = new IngredientesService(ingredientes, lanches);

    @Test
    void usaLancheExistenteNoCadastroEEdicao() {
        LanchesModel referencia = new LanchesModel();
        referencia.setId(1);
        LanchesModel existente = new LanchesModel();
        existente.setId(1);
        when(lanches.findById(1)).thenReturn(Optional.of(existente));
        when(ingredientes.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        IngredientesModel atual = new IngredientesModel();
        atual.setId(2);
        when(ingredientes.findById(2)).thenReturn(Optional.of(atual));
        IngredientesRequestDto entrada = new IngredientesRequestDto();
        entrada.setLanche(referencia);
        entrada.setIngredientes("Queijo");

        assertSame(existente, service.postIngredientes(entrada).getLanche());
        assertSame(existente, service.putIngredientes(2, entrada).getLanche());
    }

    @Test
    void rejeitaLancheInexistente() {
        LanchesModel referencia = new LanchesModel();
        referencia.setId(99);
        IngredientesRequestDto entrada = new IngredientesRequestDto();
        entrada.setLanche(referencia);
        assertThrows(ResourceNotFoundException.class, () -> service.postIngredientes(entrada));
        verify(ingredientes, never()).save(any());
    }

    @Test
    void rejeitaReferenciaSemId() {
        IngredientesRequestDto entrada = new IngredientesRequestDto();
        entrada.setLanche(new LanchesModel());
        assertThrows(InvalidRequestException.class, () -> service.postIngredientes(entrada));
        verify(ingredientes, never()).save(any());
    }
}
