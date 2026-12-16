package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.dto.BebidasRequestDto;
import com.esonego.hamburgueria.dto.BebidasResponseDto;
import com.esonego.hamburgueria.model.BebidasModel;
import com.esonego.hamburgueria.repository.BebidasRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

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
    public List<BebidasResponseDto> getBebidas() {
        return bebidasRepository.findAll()
                .stream() // usar o stream porque abro uma lista e seus objetos
                .map(bebida -> {
                    BebidasResponseDto dto = new BebidasResponseDto();
                    dto.setNome(bebida.getNome());
                    return dto;
                })
                .toList();
    }

    @Operation(summary = "Consultar bebida por id")
    @GetMapping("/{id}")
    public BebidasResponseDto getBebidasId(@PathVariable Integer id) {
        return bebidasRepository.findById(id)
                .map(bebida -> { // nao precisa de stream pra abrir porque o retorno é optional
                    BebidasResponseDto dto = new BebidasResponseDto();
                    dto.setNome(bebida.getNome());
                    return dto;
                })
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Bebida não encontrada"
                ));
    }

    @Operation(summary = "Cadastrar bebida")
    @PostMapping
    public BebidasResponseDto postBebidas(@RequestBody BebidasRequestDto bebida) {
        BebidasModel model = new BebidasModel();

        model.setNome(bebida.getNome());
        model.setPrecoCusto(bebida.getPrecoCusto());
        model.setPrecoVenda(bebida.getPrecoVenda());

        BebidasModel salvo = bebidasRepository.save(model);
        BebidasResponseDto dto = new BebidasResponseDto();

        dto.setId(salvo.getId());
        dto.setNome(salvo.getNome());

        return dto;
    }

    @Operation(summary = "Editar bebida")
    @PutMapping("/{id}")
    public BebidasResponseDto putBebibdas(@PathVariable Integer id, @RequestBody BebidasRequestDto bebida) {
        BebidasModel model = bebidasRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bebida não encontrada"));

        model.setNome(bebida.getNome());
        model.setPrecoVenda(bebida.getPrecoVenda());
        model.setPrecoCusto(bebida.getPrecoCusto());

        BebidasModel salvo = bebidasRepository.save(model);
        BebidasResponseDto dto = new BebidasResponseDto();

        dto.setId(salvo.getId());
        dto.setNome(salvo.getNome());

        return dto;
    }

    @Operation(summary = "Deletar bebida")
    @DeleteMapping("/{id}")
    public void deleteBebidas(@PathVariable Integer id) {
        bebidasRepository.deleteById(id);
    }
}