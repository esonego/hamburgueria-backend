package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.LanchesRequestDto;
import com.esonego.hamburgueria.dto.LanchesResponseDto;
import com.esonego.hamburgueria.exception.ResourceNotFoundException;
import com.esonego.hamburgueria.model.LanchesModel;
import com.esonego.hamburgueria.repository.LanchesRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;
import com.esonego.hamburgueria.exception.InvalidRequestException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Service
public class LanchesService {

    private final LanchesRepository lanchesRepository;

    public LanchesService(LanchesRepository lanchesRepository) {
        this.lanchesRepository = lanchesRepository;
    }

    public List<LanchesResponseDto> getLanches() {
        return getLanches(null);
    }

    public List<LanchesResponseDto> getLanches(String nome) {
        return getLanches(nome, null);
    }

    public List<LanchesResponseDto> getLanches(String nome, String ordemPreco) {
        Sort sort = Sort.unsorted();
        if (ordemPreco != null) {
            if (!ordemPreco.equalsIgnoreCase("asc") && !ordemPreco.equalsIgnoreCase("desc")) {
                throw new InvalidRequestException("Ordem de preço deve ser asc ou desc.");
            }
            sort = Sort.by(Sort.Direction.fromString(ordemPreco), "precoVenda").and(Sort.by("id"));
        }
        nome = nome == null ? null : nome.trim();
        List<LanchesModel> lanches = nome == null || nome.isBlank()
                ? lanchesRepository.findAll(sort)
                : lanchesRepository.findByNomeContainingIgnoreCase(nome, sort);

        return lanches.stream()
                .map(lanche -> {
                    LanchesResponseDto dto = new LanchesResponseDto();
                    dto.setId(lanche.getId());
                    dto.setNome(lanche.getNome());
                    dto.setPrecoVenda(lanche.getPrecoVenda());
                    dto.setPrecoCusto(lanche.getPrecoCusto());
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
                    dto.setPrecoVenda(lanche.getPrecoVenda());
                    dto.setPrecoCusto(lanche.getPrecoCusto());
                    return dto;
                })
                .orElseThrow(() -> new ResourceNotFoundException("Lanche não encontrado."));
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
        dto.setPrecoVenda(salvo.getPrecoVenda());
        dto.setPrecoCusto(salvo.getPrecoCusto());

        return dto;
    }

    public LanchesResponseDto putLanches(Integer id, LanchesRequestDto lanche) {
        LanchesModel model = lanchesRepository.findById(id) // objeto criado a partir de um dado recuperado
                .orElseThrow(() -> new ResourceNotFoundException("Lanche não encontrado."));

        model.setNome(lanche.getNome());
        model.setPrecoVenda(lanche.getPrecoVenda());
        model.setPrecoCusto(lanche.getPrecoCusto());

        LanchesModel salvo = lanchesRepository.save(model); // objeto recuperado com dados alterados apos usuario realizar alteracao
        LanchesResponseDto dto = new LanchesResponseDto(); // objeto dto vazio

        dto.setId(salvo.getId());
        dto.setNome(salvo.getNome());
        dto.setPrecoVenda(salvo.getPrecoVenda());
        dto.setPrecoCusto(salvo.getPrecoCusto());

        return dto; // objeto dto apos ser inserido dados a partir do salvo que sao os dados alterados
    }

    public void deleteLanches(Integer id) {

        if(!lanchesRepository.existsById(id)) {
            throw new ResourceNotFoundException("Lanche não encontrada.");
        }

        lanchesRepository.deleteById(id);
    }
}