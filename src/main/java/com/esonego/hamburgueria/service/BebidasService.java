package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.BebidasRequestDto;
import com.esonego.hamburgueria.dto.BebidasResponseDto;
import com.esonego.hamburgueria.model.BebidasModel;
import com.esonego.hamburgueria.repository.BebidasRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BebidasService {

    private final BebidasRepository bebidasRepository;

    public BebidasService(BebidasRepository bebidasRepository) {
        this.bebidasRepository = bebidasRepository;
    }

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

    public BebidasResponseDto getBebidasId(Integer id) {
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

    public BebidasResponseDto postBebidas(BebidasRequestDto bebida) {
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

    public BebidasResponseDto putBebibdas(Integer id, BebidasRequestDto bebida) {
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

    public void deleteBebidas(Integer id) {
        bebidasRepository.deleteById(id);
    }
}