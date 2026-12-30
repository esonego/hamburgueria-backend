package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.dto.BebidasRequestDto;
import com.esonego.hamburgueria.dto.BebidasResponseDto;
import com.esonego.hamburgueria.service.BebidasService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Bebidas", description = "todos os metodos para bebidas")
@RestController
@RequestMapping("/bebidas")
public class BebidasController {

    private final BebidasService bebidasService;

    public BebidasController(BebidasService bebidasService) {
        this.bebidasService = bebidasService;
    }

    @Operation(summary = "Consultar bebidas")
    @GetMapping
    public List<BebidasResponseDto> getBebidas(@RequestParam(required = false) String nome,
                                                   @RequestParam(required = false) String ordemPreco) {
        if (ordemPreco != null) {
            return bebidasService.getBebidas(nome, ordemPreco);
        }
        if (nome == null || nome.isBlank()) {
            return bebidasService.getBebidas();
        }
        return bebidasService.getBebidas(nome.trim());
    }

    @Operation(summary = "Consultar bebida por id")
    @GetMapping("/{id}")
    public BebidasResponseDto getBebidasId(@PathVariable Integer id) {
        return bebidasService.getBebidasId(id);
    }

    @Operation(summary = "Cadastrar bebida")
    @PostMapping
    public BebidasResponseDto postBebidas(@Valid @RequestBody BebidasRequestDto bebida) {
        return bebidasService.postBebidas(bebida);
    }

    @Operation(summary = "Editar bebida")
    @PutMapping("/{id}")
    public BebidasResponseDto putBebibdas(@PathVariable Integer id, @Valid @RequestBody BebidasRequestDto bebida) {
        return bebidasService.putBebibdas(id, bebida);
    }

    @Operation(summary = "Deletar bebida")
    @DeleteMapping("/{id}")
    public void deleteBebidas(@PathVariable Integer id) {
        bebidasService.deleteBebidas(id);
    }
}