package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.ClientesRequestDto;
import com.esonego.hamburgueria.dto.ClientesResponseDto;
import com.esonego.hamburgueria.dto.IngredientesRequestDto;
import com.esonego.hamburgueria.dto.IngredientesResponseDto;
import com.esonego.hamburgueria.exception.ResourceNotFoundException;
import com.esonego.hamburgueria.model.ClientesModel;
import com.esonego.hamburgueria.model.IngredientesModel;
import com.esonego.hamburgueria.repository.IngredientesRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class IngredientesService {

    private final IngredientesRepository ingredientesRepository;

    public IngredientesService(IngredientesRepository ingredientesRepository) {
        this.ingredientesRepository = ingredientesRepository;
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
        model.setLanche(ingrediente.getLanche());

        IngredientesModel salvo = ingredientesRepository.save(model);
        IngredientesResponseDto dto = new IngredientesResponseDto();

        dto.setId(salvo.getId());
        dto.setLanche(salvo.getLanche());
        dto.setIngredientes(salvo.getIngredientes());

        return dto;
    }

    public IngredientesResponseDto putIngredientes(Integer id, IngredientesRequestDto ingrediente) {
        IngredientesModel model = ingredientesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ingredientes não encontrado."));

        model.setIngredientes(ingrediente.getIngredientes());
        model.setLanche(ingrediente.getLanche());
        model.setId(ingrediente.getLanche().getId());

        IngredientesModel salvo = ingredientesRepository.save(model);
        IngredientesResponseDto dto = new IngredientesResponseDto();

        dto.setIngredientes(salvo.getIngredientes());
        dto.setLanche(salvo.getLanche());
        dto.setId(salvo.getLanche().getId());

        return dto;
    }

    public void deleteIngredientes(Integer id) {

        if(!ingredientesRepository.existsById(id)) {
            throw new ResourceNotFoundException("Ingredientes não encontrado.");
        }

        ingredientesRepository.deleteById(id);
    }
}