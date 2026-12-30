package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.ClientesRequestDto;
import com.esonego.hamburgueria.dto.ClientesResponseDto;
import com.esonego.hamburgueria.exception.ResourceNotFoundException;
import com.esonego.hamburgueria.model.ClientesModel;
import com.esonego.hamburgueria.repository.ClientesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientesService {

    private final ClientesRepository clientesRepository;

    public ClientesService(ClientesRepository clientesRepository) {
        this.clientesRepository = clientesRepository;
    }

    public List<ClientesResponseDto> getClientes() {
        return getClientes(null, null);
    }

    public List<ClientesResponseDto> getClientes(String nome, String email) {
        nome = nome == null || nome.isBlank() ? null : nome.trim();
        email = email == null || email.isBlank() ? null : email.trim();

        List<ClientesModel> clientes;
        if (nome != null && email != null) {
            clientes = clientesRepository.findByNomeContainingIgnoreCaseAndEmailContainingIgnoreCase(nome, email);
        } else if (nome != null) {
            clientes = clientesRepository.findByNomeContainingIgnoreCase(nome);
        } else if (email != null) {
            clientes = clientesRepository.findByEmailContainingIgnoreCase(email);
        } else {
            clientes = clientesRepository.findAll();
        }

        return clientes.stream()
                .map(cliente -> {
                    ClientesResponseDto dto = new ClientesResponseDto();
                    dto.setId(cliente.getId());
                    dto.setCep(cliente.getCep());
                    dto.setComplemento(cliente.getComplemento());
                    dto.setEmail(cliente.getEmail());
                    dto.setNome(cliente.getNome());
                    dto.setSobrenome(cliente.getSobrenome());
                    dto.setRua(cliente.getRua());
                    dto.setTelefone(cliente.getTelefone());
                    dto.setNumero(cliente.getNumero());
                    return dto;
                })
                .toList();
    }

    public ClientesResponseDto getClientes(Integer id) {
        return clientesRepository.findById(id)
                .map(cliente -> {
                    ClientesResponseDto dto = new ClientesResponseDto();
                    dto.setId(cliente.getId());
                    dto.setCep(cliente.getCep());
                    dto.setComplemento(cliente.getComplemento());
                    dto.setEmail(cliente.getEmail());
                    dto.setNome(cliente.getNome());
                    dto.setSobrenome(cliente.getSobrenome());
                    dto.setRua(cliente.getRua());
                    dto.setTelefone(cliente.getTelefone());
                    dto.setNumero(cliente.getNumero());
                    return dto;
                })
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado."));
    }

    public ClientesResponseDto postClientes(ClientesRequestDto cliente) {
        ClientesModel model = new ClientesModel();

        model.setCep(cliente.getCep());
        model.setComplemento(cliente.getComplemento());
        model.setEmail(cliente.getEmail().trim().toLowerCase(java.util.Locale.ROOT));
        model.setNome(cliente.getNome());
        model.setSobrenome(cliente.getSobrenome());
        model.setRua(cliente.getRua());
        model.setTelefone(cliente.getTelefone());
        model.setNumero(cliente.getNumero());

        ClientesModel salvo = clientesRepository.save(model);
        ClientesResponseDto dto = new ClientesResponseDto();

        dto.setCep(salvo.getCep());
        dto.setComplemento(salvo.getComplemento());
        dto.setEmail(salvo.getEmail());
        dto.setNome(salvo.getNome());
        dto.setSobrenome(salvo.getSobrenome());
        dto.setRua(salvo.getRua());
        dto.setTelefone(salvo.getTelefone());
        dto.setNumero(salvo.getNumero());
        dto.setId(salvo.getId());

        return dto;
    }

    public ClientesResponseDto putClientes(Integer id, ClientesRequestDto cliente) {
        ClientesModel model = clientesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado."));

        model.setCep(cliente.getCep());
        model.setComplemento(cliente.getComplemento());
        model.setEmail(cliente.getEmail().trim().toLowerCase(java.util.Locale.ROOT));
        model.setNome(cliente.getNome());
        model.setSobrenome(cliente.getSobrenome());
        model.setRua(cliente.getRua());
        model.setTelefone(cliente.getTelefone());
        model.setNumero(cliente.getNumero());

        ClientesModel salvo = clientesRepository.save(model);
        ClientesResponseDto dto = new ClientesResponseDto();

        dto.setCep(salvo.getCep());
        dto.setComplemento(salvo.getComplemento());
        dto.setEmail(salvo.getEmail());
        dto.setNome(salvo.getNome());
        dto.setSobrenome(salvo.getSobrenome());
        dto.setRua(salvo.getRua());
        dto.setTelefone(salvo.getTelefone());
        dto.setNumero(salvo.getNumero());
        dto.setId(salvo.getId());

        return dto;
    }

    public void deleteClientes(Integer id) {
        ClientesModel model = clientesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado."));

        clientesRepository.delete(model);
    }
}