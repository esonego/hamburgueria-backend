package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.IngredientesRequestDto;
import com.esonego.hamburgueria.dto.IngredientesResponseDto;
import com.esonego.hamburgueria.exception.InvalidRequestException;
import com.esonego.hamburgueria.exception.ResourceNotFoundException;
import com.esonego.hamburgueria.model.IngredientesModel;
import com.esonego.hamburgueria.model.LanchesModel;
import com.esonego.hamburgueria.repository.IngredientesRepository;
import com.esonego.hamburgueria.repository.LanchesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IngredientesService {

    private final IngredientesRepository ingredientesRepository;

    private final LanchesRepository lanchesRepository;

    public IngredientesService(IngredientesRepository ingredientesRepository, LanchesRepository lanchesRepository) {
        this.ingredientesRepository = ingredientesRepository;
        this.lanchesRepository = lanchesRepository;
    }

    public List<IngredientesResponseDto> getIngredientes() {
        return ingredientesRepository.findAll()
                .stream()
                .map(ingrediente -> {
                    IngredientesResponseDto dto = new IngredientesResponseDto();
                    dto.setId(ingrediente.getId());
                    dto.setIngredientes(ingrediente.getIngredientes());
                    dto.setLanche(ingrediente.getLanche());
                    return dto;
                })
                .toList();
    }

    public IngredientesResponseDto getIngredientesId(Integer id) {
        return ingredientesRepository.findById(id)
                .map(ingrediente -> {
                    IngredientesResponseDto dto = new IngredientesResponseDto();
                    dto.setId(ingrediente.getId());
                    dto.setIngredientes(ingrediente.getIngredientes());
                    dto.setLanche(ingrediente.getLanche());
                    return dto;
                })
                .orElseThrow(() -> new ResourceNotFoundException("Ingredientes não encontrado."));
    }

    public IngredientesResponseDto postIngredientes(IngredientesRequestDto ingrediente) {
        IngredientesModel model = new IngredientesModel();

        model.setIngredientes(ingrediente.getIngredientes());
        model.setLanche(buscarLanche(ingrediente));

        IngredientesModel salvo = ingredientesRepository.save(model);
        IngredientesResponseDto dto = new IngredientesResponseDto();

        dto.setLanche(salvo.getLanche());
        dto.setId(salvo.getId());
        dto.setIngredientes(salvo.getIngredientes());

        return dto;
    }

    public IngredientesResponseDto putIngredientes(Integer id, IngredientesRequestDto ingrediente) {
        IngredientesModel model = ingredientesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ingredientes não encontrado."));

        model.setIngredientes(ingrediente.getIngredientes());
        model.setLanche(buscarLanche(ingrediente));

        IngredientesModel salvo = ingredientesRepository.save(model);
        IngredientesResponseDto dto = new IngredientesResponseDto();

        dto.setId(salvo.getId());
        dto.setIngredientes(salvo.getIngredientes());
        dto.setLanche(salvo.getLanche());

        return dto;
    }

    private LanchesModel buscarLanche(IngredientesRequestDto ingrediente) {
        if (ingrediente.getLanche() == null || ingrediente.getLanche().getId() == null) {
            throw new InvalidRequestException("ID do lanche é obrigatório.");
        }

        return lanchesRepository.findById(ingrediente.getLanche().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Lanche não encontrado."));
    }

    public void deleteIngredientes(Integer id) {

        if(!ingredientesRepository.existsById(id)) {
            throw new ResourceNotFoundException("Ingredientes não encontrado.");
        }

        ingredientesRepository.deleteById(id);
    }
}