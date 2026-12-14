package com.esonego.hamburgueria.repository;

import com.esonego.hamburgueria.model.ClientesModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientesRepository extends JpaRepository<ClientesModel, Integer> {
}