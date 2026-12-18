package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.LanchesRequestDto;
import com.esonego.hamburgueria.dto.LanchesResponseDto;
import com.esonego.hamburgueria.model.LanchesModel;
import com.esonego.hamburgueria.repository.LanchesRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class LanchesService {

    private final LanchesRepository lanchesRepository;

    public LanchesService(LanchesRepository lanchesRepository) {
        this.lanchesRepository = lanchesRepository;
    }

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

    public LanchesResponseDto getLanchesId(Integer id) {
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

    public LanchesResponseDto postLanches(LanchesRequestDto lanche) {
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

    public LanchesResponseDto putLanches(Integer id, LanchesRequestDto lanche) {
        LanchesModel model = lanchesRepository.findById(id) // objeto criado a partir de um dado recuperado
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Lanche não encontrado"
                ));

        model.setNome(lanche.getNome());
        model.setPrecoVenda(lanche.getPrecoVenda());
        model.setPrecoCusto(lanche.getPrecoCusto());

        LanchesModel salvo = lanchesRepository.save(model); // objeto recuperado com dados alterados apos usuario realizar alteracao
        LanchesResponseDto dto = new LanchesResponseDto(); // objeto dto vazio

        dto.setId(salvo.getId());
        dto.setNome(salvo.getNome());

        return dto; // objeto dto apos ser inserido dados a partir do salvo que sao os dados alterados
    }

    public void deleteLanches(Integer id) {
        lanchesRepository.deleteById(id);
    }
}