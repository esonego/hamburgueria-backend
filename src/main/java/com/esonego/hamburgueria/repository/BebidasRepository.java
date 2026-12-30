package com.esonego.hamburgueria.repository;

import com.esonego.hamburgueria.model.BebidasModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface BebidasRepository extends JpaRepository<BebidasModel, Integer> {

    List<BebidasModel> findByNomeContainingIgnoreCase(String nome);

    List<BebidasModel> findByNomeContainingIgnoreCase(String nome, Sort sort);
}