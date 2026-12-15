package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.model.BebidasModel;
import com.esonego.hamburgueria.repository.BebidasRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Tag(name = "Bebidas", description = "todos os metodos para bebidas")
@RestController
@RequestMapping("/bebidas")
public class BebidasController {

    private final BebidasRepository bebidasRepository;

    public BebidasController(BebidasRepository bebidasRepository) {
        this.bebidasRepository = bebidasRepository;
    }

    @Operation(summary = "Consultar bebidas")
    @GetMapping
    public List<BebidasModel> getBebidas() {
        return bebidasRepository.findAll();
    }

    @Operation(summary = "Consultar bebida por id")
    @GetMapping("/{id}")
    public Optional<BebidasModel> getBebidasId(@PathVariable Integer id) {
        return bebidasRepository.findById(id);
    }

    @Operation(summary = "Cadastrar bebida")
    @PostMapping
    public BebidasModel postBebidas(@RequestBody BebidasModel bebida) {
        return bebidasRepository.save(bebida);
    }

    @Operation(summary = "Editar bebida")
    @PutMapping("/{id}")
    public BebidasModel putBebibdas(@PathVariable Integer id, @RequestBody BebidasModel bebida) {
        bebida.setId(id);
        return bebidasRepository.save(bebida);
    }

    @Operation(summary = "Deletar bebida")
    @DeleteMapping("/{id}")
    public void deleteBebidas(@PathVariable Integer id) {
        bebidasRepository.deleteById(id);
    }
}