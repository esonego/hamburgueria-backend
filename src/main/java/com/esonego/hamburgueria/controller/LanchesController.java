package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.model.LanchesModel;
import com.esonego.hamburgueria.repository.LanchesRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/lanches")
public class LanchesController {

    /* declara o repository para acessar os metodos do JpaRepository */
    private final LanchesRepository lanchesRepository;

    /* spring injeta DI pelo construtor */
    public LanchesController(LanchesRepository lanchesRepository) {
        this.lanchesRepository = lanchesRepository;
    }

    /* retornar todos os lanches */
    @GetMapping
    public List<LanchesModel> getLanches() {
        return lanchesRepository.findAll();
    }

    /* retornar o lanche pelo id dele */
    @GetMapping("/{id}")
    public Optional<LanchesModel> getLanchesId(@PathVariable Integer id) {
        return lanchesRepository.findById(id);
    }
}