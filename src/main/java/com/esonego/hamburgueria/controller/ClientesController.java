package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.dto.ClientesRequestDto;
import com.esonego.hamburgueria.dto.ClientesResponseDto;
import com.esonego.hamburgueria.model.ClientesModel;
import com.esonego.hamburgueria.repository.ClientesRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.repository.core.support.RepositoryMethodInvocationListener;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Tag(name = "Clientes", description = "todos os metodos para clientes")
@RestController
@RequestMapping("/clientes")
public class aClientesController {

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

    @Operation(summary = "Cadastrar cliente")
    @PostMapping
    public ClientesResponseDto postClientes(@RequestBody ClientesRequestDto cliente) {
        ClientesModel model = new ClientesModel();

        model.setCep(cliente.getCep());
        model.setComplemento(cliente.getComplemento());
        model.setEmail(cliente.getEmail());
        model.setNome(cliente.getNome());
        model.setSobrenome(cliente.getSobrenome());
        model.setRua(cliente.getRua());
        model.setTelefone(cliente.getTelefone());

        ClientesModel salvo = clientesRepository.save(model);
        ClientesResponseDto dto = new ClientesResponseDto();

        dto.setCep(salvo.getCep());
        dto.setComplemento(salvo.getComplemento());
        dto.setEmail(salvo.getEmail());
        dto.setId(salvo.getId());
        dto.setNome(salvo.getNome());
        dto.setSobrenome(salvo.getSobrenome());
        dto.setRua(salvo.getRua());
        dto.setTelefone(salvo.getTelefone());

        return dto;
    }

    @Operation(summary = "Atualizar cliente")
    @PutMapping
    public ClientesResponseDto putClientes(@PathVariable Integer id, @RequestBody ClientesRequestDto cliente) {
        ClientesModel model = clientesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        model.setCep(cliente.getCep());
        model.setComplemento(cliente.getComplemento());
        model.setEmail(cliente.getEmail());
        model.setNome(cliente.getNome());
        model.setSobrenome(cliente.getSobrenome());
        model.setRua(cliente.getRua());
        model.setTelefone(cliente.getTelefone());

        ClientesModel salvo = clientesRepository.save(model);
        ClientesResponseDto dto = new ClientesResponseDto();

        dto.setCep(salvo.getCep());
        dto.setComplemento(salvo.getComplemento());
        dto.setEmail(salvo.getEmail());
        dto.setId(salvo.getId());
        dto.setNome(salvo.getNome());
        dto.setSobrenome(salvo.getSobrenome());
        dto.setRua(salvo.getRua());
        dto.setTelefone(salvo.getTelefone());

        return  dto;
    }

    @Operation(summary = "Deletar cliente")
    @DeleteMapping
    public void deleteClientes(@PathVariable Integer id) {
        clientesRepository.deleteById(id);
    }
}