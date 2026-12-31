package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.dto.AdicionaisRequestDto;
import com.esonego.hamburgueria.dto.AdicionaisResponseDto;
import com.esonego.hamburgueria.service.AdicionaisService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Adicionais", description = "Adicionais universais ou específicos de lanches")
@RestController
@RequestMapping("/adicionais")
public class AdicionaisController {

    private final AdicionaisService adicionaisService;

    public AdicionaisController(AdicionaisService adicionaisService) {
        this.adicionaisService = adicionaisService;
    }

    @Operation(summary = "Consultar adicionais disponíveis")
    @GetMapping
    public List<AdicionaisResponseDto> getAdicionais(@RequestParam(required = false) Integer lancheId) {
        return adicionaisService.getAdicionais(lancheId);
    }

    @Operation(summary = "Consultar adicional por id")
    @GetMapping("/{id}")
    public AdicionaisResponseDto getAdicionaisId(@PathVariable Integer id) {
        return adicionaisService.getAdicionaisId(id);
    }

    @Operation(summary = "Cadastrar adicional")
    @PostMapping
    public AdicionaisResponseDto postAdicionais(@Valid @RequestBody AdicionaisRequestDto entrada) {
        return adicionaisService.postAdicionais(entrada);
    }

    @Operation(summary = "Editar adicional")
    @PutMapping("/{id}")
    public AdicionaisResponseDto putAdicionais(@PathVariable Integer id, @Valid @RequestBody AdicionaisRequestDto entrada) {
        return adicionaisService.putAdicionais(id, entrada);
    }

    @Operation(summary = "Deletar adicional")
    @DeleteMapping("/{id}")
    public void deleteAdicionais(@PathVariable Integer id) {
        adicionaisService.deleteAdicionais(id);
    }
}
