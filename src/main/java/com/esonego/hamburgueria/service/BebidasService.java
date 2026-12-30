package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.BebidasRequestDto;
import com.esonego.hamburgueria.dto.BebidasResponseDto;
import com.esonego.hamburgueria.exception.ResourceNotFoundException;
import com.esonego.hamburgueria.model.BebidasModel;
import com.esonego.hamburgueria.repository.BebidasRepository;
import org.springframework.jmx.access.MBeanProxyFactoryBean;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;
import com.esonego.hamburgueria.exception.InvalidRequestException;

import java.util.List;

@Service
public class BebidasService {

    private final BebidasRepository bebidasRepository;

    public BebidasService(BebidasRepository bebidasRepository) {
        this.bebidasRepository = bebidasRepository;
    }

    public List<BebidasResponseDto> getBebidas() {
        return getBebidas(null);
    }

    public List<BebidasResponseDto> getBebidas(String nome) {
        return getBebidas(nome, null);
    }

    public List<BebidasResponseDto> getBebidas(String nome, String ordemPreco) {
        Sort sort = Sort.unsorted();
        if (ordemPreco != null) {
            if (!ordemPreco.equalsIgnoreCase("asc") && !ordemPreco.equalsIgnoreCase("desc")) {
                throw new InvalidRequestException("Ordem de preço deve ser asc ou desc.");
            }
            sort = Sort.by(Sort.Direction.fromString(ordemPreco), "precoVenda").and(Sort.by("id"));
        }
        nome = nome == null ? null : nome.trim();
        List<BebidasModel> bebidas = nome == null || nome.isBlank()
                ? bebidasRepository.findAll(sort)
                : bebidasRepository.findByNomeContainingIgnoreCase(nome, sort);

        return bebidas.stream()
                .map(bebida -> {
                    BebidasResponseDto dto = new BebidasResponseDto();
                    dto.setId(bebida.getId());
                    dto.setNome(bebida.getNome());
                    dto.setPrecoVenda(bebida.getPrecoVenda());
                    dto.setPrecoCusto(bebida.getPrecoCusto());
                    return dto;
                })
                .toList();
    }

    public BebidasResponseDto getBebidasId(Integer id) {
        return bebidasRepository.findById(id)
                .map(bebida -> { // nao precisa de stream pra abrir porque o retorno é optional
                    BebidasResponseDto dto = new BebidasResponseDto();
                    dto.setId(bebida.getId());
                    dto.setNome(bebida.getNome());
                    dto.setPrecoVenda(bebida.getPrecoVenda());
                    dto.setPrecoCusto(bebida.getPrecoCusto());
                    return dto;
                })
                .orElseThrow(() -> new ResourceNotFoundException("Bebida não encontrada."));
    }

    public BebidasResponseDto postBebidas(BebidasRequestDto bebida) {
        BebidasModel model = new BebidasModel();

        model.setNome(bebida.getNome());
        model.setPrecoCusto(bebida.getPrecoCusto());
        model.setPrecoVenda(bebida.getPrecoVenda());

        BebidasModel salvo = bebidasRepository.save(model);
        BebidasResponseDto dto = new BebidasResponseDto();

        dto.setId(salvo.getId());
        dto.setNome(salvo.getNome());
        dto.setPrecoVenda(salvo.getPrecoVenda());
        dto.setPrecoCusto(salvo.getPrecoCusto());

        return dto;
    }

    public BebidasResponseDto putBebibdas(Integer id, BebidasRequestDto bebida) {
        BebidasModel model = bebidasRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bebida não encontrada."));

        model.setNome(bebida.getNome());
        model.setPrecoVenda(bebida.getPrecoVenda());
        model.setPrecoCusto(bebida.getPrecoCusto());

        BebidasModel salvo = bebidasRepository.save(model);
        BebidasResponseDto dto = new BebidasResponseDto();

        dto.setId(salvo.getId());
        dto.setNome(salvo.getNome());
        dto.setPrecoVenda(salvo.getPrecoVenda());
        dto.setPrecoCusto(salvo.getPrecoCusto());

        return dto;
    }

    public void deleteBebidas(Integer id) {

        if(!bebidasRepository.existsById(id)) {
            throw new ResourceNotFoundException("Bebida não encontrada.");
        }

        bebidasRepository.deleteById(id);
    }
}