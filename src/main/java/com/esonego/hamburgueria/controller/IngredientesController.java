package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.dto.IngredientesRequestDto;
import com.esonego.hamburgueria.dto.IngredientesResponseDto;
import com.esonego.hamburgueria.service.IngredientesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Ingredientes", description = "todos os metodos para ingredientes")
@RestController
@RequestMapping("/ingredientes")
public class IngredientesController {

    private final IngredientesService ingredientesService;

    public IngredientesController(IngredientesService ingredientesService) {
        this.ingredientesService = ingredientesService;
    }

    @Operation(summary = "Consultar ingredientes")
    @GetMapping
    public List<IngredientesResponseDto> getIngredientes(@RequestParam(required = false) Integer lancheId,
                                                         @RequestParam(required = false) String ingredientes) {
        if (lancheId == null && (ingredientes == null || ingredientes.isBlank())) {
            return ingredientesService.getIngredientes();
        }
        return ingredientesService.getIngredientes(lancheId, ingredientes);
    }

    @Operation(summary = "Consultar ingrediente")
    @GetMapping("/{id}")
    public IngredientesResponseDto getIngredientesId(@PathVariable Integer id) {
        return ingredientesService.getIngredientesId(id);
    }

    @Operation(summary = "Cadastrar ingrediente")
    @PostMapping
    public IngredientesResponseDto postIngredientes(@Valid @RequestBody IngredientesRequestDto ingrediente) {
        return ingredientesService.postIngredientes(ingrediente);
    }

    @Operation(summary = "Editar ingrediente")
    @PutMapping("/{id}")
    public IngredientesResponseDto putIngredientes(@PathVariable Integer id, @Valid @RequestBody IngredientesRequestDto ingrediente) {
        return ingredientesService.putIngredientes(id, ingrediente);
    }

    @Operation(summary = "Deletar ingrediente")
    @DeleteMapping("/{id}")
    public void deleteIngredientes(@PathVariable Integer id) {
        ingredientesService.deleteIngredientes(id);
    }
}