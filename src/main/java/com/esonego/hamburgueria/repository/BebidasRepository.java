package com.esonego.hamburgueria.repository;

import com.esonego.hamburgueria.model.BebidasModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BebidasRepository extends JpaRepository<BebidasModel, Integer> {

    List<BebidasModel> findByNomeContainingIgnoreCase(String nome);
}