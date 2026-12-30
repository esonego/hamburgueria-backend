package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.dto.LanchesRequestDto;
import com.esonego.hamburgueria.dto.LanchesResponseDto;
import com.esonego.hamburgueria.service.LanchesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Lanches", description = "todos os metodos para lanches")
@RestController
@RequestMapping("/lanches")
public class LanchesController {

    private final LanchesService lanchesService;

    public LanchesController(LanchesService lanchesService) {
        this.lanchesService = lanchesService;
    }

    @Operation(summary = "Consultar lanches")
    @GetMapping
    public List<LanchesResponseDto> getLanches(@RequestParam(required = false) String nome,
                                                   @RequestParam(required = false) String ordemPreco) {
        if (ordemPreco != null) {
            return lanchesService.getLanches(nome, ordemPreco);
        }
        if (nome == null || nome.isBlank()) {
            return lanchesService.getLanches();
        }
        return lanchesService.getLanches(nome.trim());
    }

    @Operation(summary = "Consultar lanche por id")
    @GetMapping("/{id}")
    public LanchesResponseDto getLanchesId(@PathVariable Integer id) {
        return lanchesService.getLanchesId(id);
    }

    @Operation(summary = "Cadastrar lanche")
    @PostMapping
    public LanchesResponseDto postLanches(@Valid @RequestBody LanchesRequestDto lanche) {
        return lanchesService.postLanches(lanche);
    }

    @Operation(summary = "Editar lanche")
    @PutMapping("/{id}")
    public LanchesResponseDto putLanches(@PathVariable Integer id, @Valid @RequestBody LanchesRequestDto lanche) {
        return lanchesService.putLanches(id, lanche);
    }

    @Operation(summary = "Deletar lanche")
    @DeleteMapping("/{id}")
    public void deleteLanches(@PathVariable Integer id) {
        lanchesService.deleteLanches(id);
    }
}