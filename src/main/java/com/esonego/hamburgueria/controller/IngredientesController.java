package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.dto.IngredientesRequestDto;
import com.esonego.hamburgueria.dto.IngredientesResponseDto;
import com.esonego.hamburgueria.model.IngredientesModel;
import com.esonego.hamburgueria.repository.IngredientesRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Tag(name = "Ingredientes", description = "todos os metodos para ingredientes")
@RestController
@RequestMapping("/ingredientes")
public class IngredientesController {

    private final IngredientesRepository ingredientesRepository;

    public IngredientesController(IngredientesRepository ingredientesRepository) {
        this.ingredientesRepository = ingredientesRepository;
    }

    @Operation(summary = "Consultar ingredientes")
    @GetMapping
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

    @Operation(summary = "Consultar ingrediente")
    @GetMapping("/{id}")
    public IngredientesResponseDto getIngredientesId(@PathVariable Integer id) {
        return ingredientesRepository.findById(id)
                .map(ingrediente -> {
                    IngredientesResponseDto dto = new IngredientesResponseDto();
                    dto.setId(ingrediente.getId());
                    dto.setIngredientes(ingrediente.getIngredientes());
                    dto.setLanche(ingrediente.getLanche());
                    return dto;
                })
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Ingrediente não encontrado"
                ));
    }

    @Operation(summary = "Cadastrar ingrediente")
    @PostMapping
    public IngredientesResponseDto postIngredientes(@RequestBody IngredientesRequestDto ingrediente) {
        IngredientesModel model = new IngredientesModel();

        model.setIngredientes(ingrediente.getIngredientes());
        model.setLanche(ingrediente.getLanche());

        IngredientesModel salvo = ingredientesRepository.save(model);
        IngredientesResponseDto dto = new IngredientesResponseDto();

        dto.setLanche(model.getLanche());
        dto.setIngredientes(model.getIngredientes());

        return dto;
    }

    @Operation(summary = "Editar ingrediente")
    @PutMapping
    public IngredientesResponseDto postIngredientes(@PathVariable Integer id, @RequestBody IngredientesRequestDto ingrediente) {
        IngredientesModel model = ingredientesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ingrediente não encontrado"));

        model.setLanche(ingrediente.getLanche());
        model.setIngredientes(ingrediente.getIngredientes());

        IngredientesModel salvo = ingredientesRepository.save(model);
        IngredientesResponseDto dto = new IngredientesResponseDto();

        dto.setLanche(model.getLanche());
        dto.setIngredientes(model.getIngredientes());

        return dto;
    }

    @Operation(summary = "Deletar ingrediente")
    @DeleteMapping
    public void deleteIngredientes(@PathVariable Integer id) {
        ingredientesRepository.deleteById(id);
    }
}