package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.model.LanchesModel;
import com.esonego.hamburgueria.repository.BebidasRepository;
import com.esonego.hamburgueria.repository.LanchesRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Tag(name = "Lanches", description = "todos os metodos para lanches")
@RestController
@RequestMapping("/lanches")
public class LanchesController {

    /* declara o repository para acessar os metodos do JpaRepository */
    private final LanchesRepository lanchesRepository;
    private final BebidasRepository bebidasRepository;

    /* spring injeta DI pelo construtor */
    public LanchesController(LanchesRepository lanchesRepository, BebidasRepository bebidasRepository) {
        this.lanchesRepository = lanchesRepository;
        this.bebidasRepository = bebidasRepository;
    }

    /* retornar todos os lanches */
    @Operation(summary = "Consultar lanches")
    @GetMapping
    public List<LanchesModel> getLanches() {
        return lanchesRepository.findAll();
    }

    /* retornar o lanche pelo id dele */
    @Operation(summary = "Consultar lanche por id")
    @GetMapping("/{id}")
    public Optional<LanchesModel> getLanchesId(@PathVariable Integer id) {
        return lanchesRepository.findById(id);
    }

    @Operation(summary = "Cadastrar lanche")
    @PostMapping
    public LanchesModel postLanches(@RequestBody LanchesModel lanche) {
        return lanchesRepository.save(lanche);
    }

    @Operation(summary = "Editar lanche")
    @PutMapping("/{id}")
    public LanchesModel putLanches(@PathVariable Integer id, @RequestBody LanchesModel lanche) {
        lanche.setId(id);
        return lanchesRepository.save(lanche);
    }

    @Operation(summary = "Deletar lanche")
    @DeleteMapping("/{id}")
    public void deleteLanches(@PathVariable Integer id, @RequestBody LanchesModel lanche) {
        lanchesRepository.deleteById(id);
    }
}