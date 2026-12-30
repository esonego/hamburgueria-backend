package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.dto.ClientesRequestDto;
import com.esonego.hamburgueria.dto.ClientesResponseDto;
import com.esonego.hamburgueria.service.ClientesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Clientes", description = "todos os metodos para clientes")
@RestController
@RequestMapping("/clientes")
public class ClientesController {

    private final ClientesService clientesService;

    public ClientesController(ClientesService clientesService) {
        this.clientesService = clientesService;
    }

    @Operation(summary = "Consultar clientes")
    @GetMapping
    public List<ClientesResponseDto> getClientes(@RequestParam(required = false) String nome,
                                                   @RequestParam(required = false) String email) {
        if ((nome == null || nome.isBlank()) && (email == null || email.isBlank())) {
            return clientesService.getClientes();
        }
        return clientesService.getClientes(nome, email);
    }

    @Operation(summary = "Consultar cliente por id")
    @GetMapping("/{id}")
    public ClientesResponseDto getClientes(@PathVariable Integer id) {
        return clientesService.getClientes(id);
    }

    @Operation(summary = "Cadastrar cliente")
    @PostMapping
    public ClientesResponseDto postClientes(@Valid @RequestBody ClientesRequestDto cliente) {
        return clientesService.postClientes(cliente);
    }

    @Operation(summary = "Atualizar cliente")
    @PutMapping("/{id}")
    public ClientesResponseDto putClientes(@PathVariable Integer id, @Valid @RequestBody ClientesRequestDto cliente) {
        return clientesService.putClientes(id, cliente);
    }

    @Operation(summary = "Deletar cliente")
    @DeleteMapping("/{id}")
    public void deleteClientes(@PathVariable Integer id) {
        clientesService.deleteClientes(id);
    }
}