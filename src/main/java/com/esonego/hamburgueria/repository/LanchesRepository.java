package com.esonego.hamburgueria.repository;

import com.esonego.hamburgueria.model.LanchesModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface LanchesRepository extends JpaRepository<LanchesModel, Integer> {

    List<LanchesModel> findByNomeContainingIgnoreCase(String nome);

    List<LanchesModel> findByNomeContainingIgnoreCase(String nome, Sort sort);
}