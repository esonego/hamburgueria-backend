package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.dto.ClientesResponseDto;
import com.esonego.hamburgueria.model.ClientesModel;
import com.esonego.hamburgueria.repository.ClientesRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Tag(name = "Clientes", description = "todos os metodos para clientes")
@RestController
@RequestMapping("/clientes")
public class ClientesController {

    private final ClientesRepository clientesRepository;

    public ClientesController(ClientesRepository clientesRepository) {
        this.clientesRepository = clientesRepository;
    }

    @Operation(summary = "Consultar clientes")
    @GetMapping
    public List<ClientesResponseDto> getClientes() {
        return clientesRepository.findAll()
                .stream()
                .map(cliente -> {
                    ClientesResponseDto dto = new ClientesResponseDto();
                    dto.setCep(cliente.getCep());
                    dto.setComplemento(cliente.getComplemento());
                    dto.setEmail(cliente.getEmail());
                    dto.setId(cliente.getId());
                    dto.setNome(cliente.getNome());
                    dto.setSobrenome(cliente.getSobrenome());
                    dto.setRua(cliente.getRua());
                    dto.setTelefone(cliente.getTelefone());
                    return dto;
                })
                .toList();
    }

    @Operation(summary = "Consultar cliente por id")
    @GetMapping("/{id}")
    public ClientesResponseDto getClientes(@PathVariable Integer id) {
        return clientesRepository.findById(id)
                .map(cliente -> {
                    ClientesResponseDto dto = new ClientesResponseDto();
                    dto.setCep(cliente.getCep());
                    dto.setComplemento(cliente.getComplemento());
                    dto.setEmail(cliente.getEmail());
                    dto.setId(cliente.getId());
                    dto.setNome(cliente.getNome());
                    dto.setSobrenome(cliente.getSobrenome());
                    dto.setRua(cliente.getRua());
                    dto.setTelefone(cliente.getTelefone());
                    return dto;
                })
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Cliente não encontrado"
                ));
    }
}