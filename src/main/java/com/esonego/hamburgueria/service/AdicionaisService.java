package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.AdicionaisRequestDto;
import com.esonego.hamburgueria.dto.AdicionaisResponseDto;
import com.esonego.hamburgueria.exception.InvalidRequestException;
import com.esonego.hamburgueria.exception.ResourceNotFoundException;
import com.esonego.hamburgueria.model.AdicionaisModel;
import com.esonego.hamburgueria.model.LanchesModel;
import com.esonego.hamburgueria.repository.AdicionaisRepository;
import com.esonego.hamburgueria.repository.LanchesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdicionaisService {

    private final AdicionaisRepository adicionaisRepository;
    private final LanchesRepository lanchesRepository;

    public AdicionaisService(AdicionaisRepository adicionaisRepository, LanchesRepository lanchesRepository) {
        this.adicionaisRepository = adicionaisRepository;
        this.lanchesRepository = lanchesRepository;
    }

    public List<AdicionaisResponseDto> getAdicionais(Integer lancheId) {
        List<AdicionaisModel> adicionais;
        if (lancheId == null) {
            adicionais = adicionaisRepository.findAll();
        } else {
            if (!lanchesRepository.existsById(lancheId)) {
                throw new ResourceNotFoundException("Lanche não encontrado.");
            }
            adicionais = adicionaisRepository.findDisponiveis(lancheId);
        }
        return adicionais.stream().map(this::resposta).toList();
    }

    public AdicionaisResponseDto getAdicionaisId(Integer id) {
        return resposta(buscar(id));
    }

    public AdicionaisResponseDto postAdicionais(AdicionaisRequestDto entrada) {
        AdicionaisModel model = new AdicionaisModel();
        preencher(model, entrada);
        return resposta(adicionaisRepository.save(model));
    }

    public AdicionaisResponseDto putAdicionais(Integer id, AdicionaisRequestDto entrada) {
        AdicionaisModel model = buscar(id);
        preencher(model, entrada);
        return resposta(adicionaisRepository.save(model));
    }

    public void deleteAdicionais(Integer id) {
        adicionaisRepository.delete(buscar(id));
    }

    private AdicionaisModel buscar(Integer id) {
        return adicionaisRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Adicional não encontrado."));
    }

    private void preencher(AdicionaisModel model, AdicionaisRequestDto entrada) {
        LanchesModel lanche = null;
        if (entrada.getLanche() != null) {
            if (entrada.getLanche().getId() == null) {
                throw new InvalidRequestException("ID do lanche é obrigatório.");
            }
            lanche = lanchesRepository.findById(entrada.getLanche().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Lanche não encontrado."));
        }
        model.setNome(entrada.getNome());
        model.setPreco(entrada.getPreco());
        model.setLanche(lanche);
    }

    private AdicionaisResponseDto resposta(AdicionaisModel model) {
        AdicionaisResponseDto dto = new AdicionaisResponseDto();
        dto.setId(model.getId());
        dto.setNome(model.getNome());
        dto.setPreco(model.getPreco());
        dto.setLanche(model.getLanche());
        return dto;
    }
}
