package com.esonego.hamburgueria.repository;

import com.esonego.hamburgueria.model.ClientesModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ClientesRepository extends JpaRepository<ClientesModel, Integer> {

    List<ClientesModel> findByNomeContainingIgnoreCase(String nome);

    List<ClientesModel> findByEmailContainingIgnoreCase(String email);

    List<ClientesModel> findByNomeContainingIgnoreCaseAndEmailContainingIgnoreCase(String nome, String email);

    // metodo para puxar pelo nome
    Optional<ClientesModel> findByNome(String nome);

    // metodo para deletar pelo nome
    Optional<ClientesModel> deleteByNome(String nome);
}