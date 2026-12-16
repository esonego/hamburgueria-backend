package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.dto.LanchesRequestDto;
import com.esonego.hamburgueria.dto.LanchesResponseDto;
import com.esonego.hamburgueria.model.LanchesModel;
import com.esonego.hamburgueria.repository.BebidasRepository;
import com.esonego.hamburgueria.repository.LanchesRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Tag(name = "Lanches", description = "todos os metodos para lanches")
@RestController
@RequestMapping("/lanches")
public class LanchesController {

    /* declara o repository para acessar os metodos do JpaRepository */
    private final LanchesRepository lanchesRepository;

    /* spring injeta DI pelo construtor */
    public LanchesController(LanchesRepository lanchesRepository, BebidasRepository bebidasRepository) {
        this.lanchesRepository = lanchesRepository;
    }

    /* retornar todos os lanches */
    @Operation(summary = "Consultar lanches")
    @GetMapping
    public List<LanchesResponseDto> getLanches() {
        return lanchesRepository.findAll()
                .stream()
                .map(lanche -> {
                    LanchesResponseDto dto = new LanchesResponseDto();
                    dto.setId(lanche.getId());
                    dto.setNome(lanche.getNome());
                    return dto;
                })
                .toList();
    }

    /* retornar o lanche pelo id dele */
    @Operation(summary = "Consultar lanche por id")
    @GetMapping("/{id}")
    public LanchesResponseDto getLanchesId(@PathVariable Integer id) {
        return lanchesRepository.findById(id)
                .map(lanche -> {
                    LanchesResponseDto dto = new LanchesResponseDto();
                    dto.setId(lanche.getId());
                    dto.setNome(lanche.getNome());
                    return dto;
                })
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Lanche não encontrado"
                ));
    }

    @Operation(summary = "Cadastrar lanche")
    @PostMapping
    public LanchesResponseDto postLanches(@RequestBody LanchesRequestDto lanche) {
        LanchesModel model = new LanchesModel(); // objeto vazio

        model.setNome(lanche.getNome());
        model.setPrecoVenda(lanche.getPrecoVenda());
        model.setPrecoCusto(lanche.getPrecoCusto());

        LanchesModel salvo = lanchesRepository.save(model); // objeto com dados novos a partir do vazio, preenchido pelo usuario
        LanchesResponseDto dto = new LanchesResponseDto();

        dto.setId(salvo.getId());
        dto.setNome(salvo.getNome());

        return dto;
    }

    @Operation(summary = "Editar lanche")
    @PutMapping("/{id}")
    public LanchesResponseDto putLanches(@PathVariable Integer id, @RequestBody LanchesRequestDto lanche) {
        LanchesModel model = lanchesRepository.findById(id) // objeto criado a partir de um dado recuperado
                .orElseThrow(() -> new RuntimeException("Lanche não encontrado"));

        model.setNome(lanche.getNome());
        model.setPrecoVenda(lanche.getPrecoVenda());
        model.setPrecoCusto(lanche.getPrecoCusto());

        LanchesModel salvo = lanchesRepository.save(model); // objeto recuperado com dados alterados apos usuario realizar alteracao
        LanchesResponseDto dto = new LanchesResponseDto(); // objeto dto vazio

        dto.setId(salvo.getId());
        dto.setNome(salvo.getNome());

        return dto; // objeto dto apos ser inserido dados a partir do salvo que sao os dados alterados
    }

    @Operation(summary = "Deletar lanche")
    @DeleteMapping("/{id}")
    public void deleteLanches(@PathVariable Integer id, @RequestBody LanchesModel lanche) {
        lanchesRepository.deleteById(id);
    }
}